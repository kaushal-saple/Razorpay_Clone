package com.Kaushal.razorpayClone.merchant.entity;

import com.Kaushal.razorpayClone.common.entity.BaseEntity;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Table(name = "merchant_webhook_config")
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MerchantWebhookConfig extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY , optional = false)
    @JoinColumn(name = "merchant_id" ,  nullable = false)
    private Merchant merchant;

    @Column(length = 100, nullable = false)
    private String targetURL;

    @Column(length = 250)
    private String webhookSecretHash;

    @Column(nullable = false)
    private boolean enabled=true;

    @Column(length = 255)
    private String eventTypes;

}
