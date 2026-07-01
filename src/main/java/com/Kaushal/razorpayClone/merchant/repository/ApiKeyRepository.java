package com.Kaushal.razorpayClone.merchant.repository;

import com.Kaushal.razorpayClone.merchant.entity.ApiKey;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ApiKeyRepository extends JpaRepository<ApiKey, UUID> {
}
