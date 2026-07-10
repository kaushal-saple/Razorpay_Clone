package com.Kaushal.razorpayClone.payment.repository;

import com.Kaushal.razorpayClone.payment.entity.OrderRecord;
import com.Kaushal.razorpayClone.payment.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PaymentRepository extends JpaRepository<Payment, UUID> {
    List<Payment> findByOrder(OrderRecord orderRecord);

    Optional<Payment> findByIdAndMerchantId(UUID paymentId, UUID merchantId);
}
