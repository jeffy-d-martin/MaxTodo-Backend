package com.jeffy.MaxTodo.repository;

import com.jeffy.MaxTodo.entity.AuthIdentity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AuthIdentityRepository extends JpaRepository<AuthIdentity, Long> {
    Optional<AuthIdentity> findByProviderAndProviderUserId(String provider, String providerUserId);
}