package com.biztrack.inventoryhub.service;

import com.biztrack.inventoryhub.Request.LoginRequest;
import com.biztrack.inventoryhub.Request.SignupRequest;
import com.biztrack.inventoryhub.Response.LoginResponse;
import com.biztrack.inventoryhub.entity.User;
import com.biztrack.inventoryhub.entity.UserToken;
import com.biztrack.inventoryhub.exception.CustomException;
import com.biztrack.inventoryhub.exception.ErrorCode;
import com.biztrack.inventoryhub.repository.UserRepository;
import com.biztrack.inventoryhub.repository.UserTokenRepository;
import com.biztrack.inventoryhub.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final UserTokenRepository tokenRepository;
    private final JwtUtil jwtUtil;

    //  SIGNUP
    public void signup(SignupRequest request) {

         Optional<User> userOptional = userRepository.findByUsername(request.getUsername());

         if(userOptional.isPresent()){
             throw new CustomException(
                        ErrorCode.INVALID_REQUEST,
                        "User with username "  + request.getUsername() + " already exists"
                 );
         }

         User user = new User();

        user.setName(request.getName());
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());

        //  Hash the password manually
        String hashedPassword = BCrypt.hashpw(request.getPassword(), BCrypt.gensalt());
        user.setPassword(hashedPassword);

        user.setRole(request.getRole() != null ? request.getRole() : "USER");
        user.setActive(true);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        userRepository.save(user);
    }

    //  LOGIN
    public LoginResponse login(LoginRequest request) {

        // Find user by username or email
        User user = userRepository
                .findByUsernameOrEmail(request.getUsernameOrEmail(),
                        request.getUsernameOrEmail())
                .orElseThrow(() ->
                new CustomException(ErrorCode.INVALID_REQUEST, "User not found"));

        // Verify password manually
        if (!BCrypt.checkpw(request.getPassword(), user.getPassword())) {
            throw new CustomException(ErrorCode.INVALID_REQUEST, "Invalid password");
        }
        // Generating Access Token this is short lived token this will not store in db
        String accessToken = jwtUtil.generateToken(user.getUsername());
        String refreshToken = null;
// 🔎 refresh token reuse logic
        Optional<UserToken> existingToken =
                tokenRepository.findTopByUserAndRevokedFalseOrderByIdDesc(user);

        if (existingToken.isPresent() && existingToken.get().getExpiryDate().isAfter(LocalDateTime.now())) {
            refreshToken = existingToken.get().getToken();
        }else {
            refreshToken = generateRefreshToken(user);
        }

        return new LoginResponse(accessToken, refreshToken);

    }

    // REFRESH TOKEN GENERATION (stored in DB)
    public String generateRefreshToken(User user) {

        // Use 7 days validity
        long REFRESH_TOKEN_VALIDITY = 1000L * 60 * 60 * 24 * 7; // 7 days

        String refreshToken = jwtUtil.generateToken(user.getUsername(), REFRESH_TOKEN_VALIDITY);

        UserToken token = new UserToken();
        token.setToken(refreshToken);
        token.setUser(user);
        token.setRevoked(false);
        token.setCreatedAt(LocalDateTime.now());
        token.setExpiryDate(LocalDateTime.now().plusDays(7));

        tokenRepository.save(token);

        return refreshToken;
    }


}
