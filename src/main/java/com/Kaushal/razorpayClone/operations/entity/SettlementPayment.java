package com.Kaushal.razorpayClone.operations.entity;

import com.Kaushal.razorpayClone.common.entity.BaseEntity;
import jakarta.persistence.*;

@Entity
@Table(name="settlement_payment")
public class SettlementPayment extends BaseEntity {

    @EmbeddedId
    private SettlementPaymentId id;

    @MapsId("settlementId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(nullable = false, name ="settlement_id")
    private Settlement settlement;
}
