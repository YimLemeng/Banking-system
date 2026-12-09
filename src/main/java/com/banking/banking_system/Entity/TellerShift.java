package com.banking.banking_system.Entity;

import com.banking.banking_system.Entity.Enum.Currency;
import com.banking.banking_system.Entity.Enum.ShiftStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "teller_shifts")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class TellerShift extends BaseEntity {

    @Column(nullable = false, unique = true, length = 30)
    private String shiftCode;

    @Column(nullable = false, length = 50)
    private String tellerUsername;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    @Builder.Default
    private Currency currency = Currency.USD;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal openingCash;

    @Column(precision = 19, scale = 4)
    private BigDecimal systemExpectedCash;

    @Column(precision = 19, scale = 4)
    private BigDecimal actualClosingCash;

    @Column(precision = 19, scale = 4)
    private BigDecimal variance;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private ShiftStatus status = ShiftStatus.OPEN;

    @Column(nullable = false)
    private Instant openedAt;

    private Instant closedAt;

    private String notes;
}
