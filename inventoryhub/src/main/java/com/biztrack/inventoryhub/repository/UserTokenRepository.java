package com.biztrack.inventoryhub.repository;

import com.biztrack.inventoryhub.entity.User;
import com.biztrack.inventoryhub.entity.UserToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserTokenRepository extends JpaRepository<UserToken, Long> {

    Optional<UserToken> findByToken(String token);

    List<UserToken> findByUserIdAndRevokedFalse(Long userId);
    Optional<UserToken> findTopByUserAndRevokedFalseOrderByIdDesc(User user);



}
