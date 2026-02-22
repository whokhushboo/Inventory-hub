package com.biztrack.inventoryhub.Filter;

import com.biztrack.inventoryhub.entity.User;
import com.biztrack.inventoryhub.repository.UserRepository;
import com.biztrack.inventoryhub.repository.UserTokenRepository;
import com.biztrack.inventoryhub.security.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter  {  //ye filter har request me ek hi baar chalega
   //means Spring automatically inject karega.
    private final JwtUtil jwtUtil;    //token read and validate
    private final UserRepository userRepository;   //DB se user laana
    private final UserTokenRepository tokenRepository;   ///Db m token check krna

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {     //har HTTP request par run hota hai

        String authHeader = request.getHeader("Authorization");//we check if request sent a token

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {//if header missing skip auth
            filterChain.doFilter(request, response);
            return;    //filter does nothing
                       //request moves forward
        }

        String token = authHeader.substring(7);
        //Extract username from token
        String username = jwtUtil.extractUsername(token);

       // If authentication already exists, skip.  Prevents re-authentication in same request
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            //This username actually exists in DB
            User user = userRepository.findByUsername(username)
                    .orElse(null);

            // check token exists in DB & not revoked
            boolean validTokenInDb = tokenRepository.findByToken(token)
                    .map(t -> !t.isRevoked())
                    .orElse(false);

            if (user != null &&
                    jwtUtil.isTokenValid(token, username) &&
                    validTokenInDb) {

                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(
                                user, null, List.of());

                auth.setDetails(
                        new WebAuthenticationDetailsSource().buildDetails(request)
                );

                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }

        filterChain.doFilter(request, response);
    }
}
