package com.banking.banking_system.Entity;

import com.banking.banking_system.Entity.Enum.ApprovalStatus;
import com.banking.banking_system.Entity.Enum.TransactionType;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "pending_transaction")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class PendingTransaction extends BaseEntity {

    @Column(nullable = false, unique = true, length = 36)
    private String requestRef;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TransactionType transactionType;

    @Column(length = 20)
    private String targetAccountNumber;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal amount;

    private String description;

    @Column(nullable = false, length = 50)
    private String makerUsername;

    @Column(length = 50)
    private String checkerUsername;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private ApprovalStatus status = ApprovalStatus.PENDING;

    private String rejectionReason;

    private Instant reviewedAt;
}
