package com.example.luckyDraw.repository;

import com.example.luckyDraw.entity.UserRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRegistrationRepository
        extends JpaRepository<UserRegistration, Long> {

    Optional<UserRegistration> findByAadharHash(String aadharHash);
}

