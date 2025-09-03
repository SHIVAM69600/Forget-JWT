package com.shivam.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.shivam.entity.OtpRequest;

public interface OtpRepository extends JpaRepository<OtpRequest, Long> {
    @Query(value = "SELECT * FROM otp WHERE email = :email AND otp = :otp", nativeQuery = true)

    Optional<OtpRequest> findByEmailAndOtp(String email, String otp);
}

