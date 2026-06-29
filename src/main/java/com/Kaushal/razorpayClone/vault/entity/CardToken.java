package com.Kaushal.razorpayClone.vault.entity;

import jakarta.persistence.*;


import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name="card_token")
public class CardToken {

    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    private UUID id;

    @Column(nullable=false , unique=true , length = 50)
    private String token;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vault_card" ,  nullable = false)
    private VaultCard vaultCard;

    @Column(nullable=false)
    private UUID customer;

    @Column(nullable=false)
    private UUID merchant;

    private LocalDateTime revokedAt;

}
