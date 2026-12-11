package com.banking.banking_system.Dto.approval;

import com.banking.banking_system.Entity.Enum.TransactionType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MakerCheckerRequest {

    @NotNull(message = "Transaction type is required (WITHDRAW or TRANSFER)")
    private TransactionType transactionType;

    @NotBlank(message = "Source account number is required")
    private String sourceAccountNumber;

    private String targetAccountNumber;

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.01", message = "Amount must be greater than zero")
    private BigDecimal amount;

    private String description;
}
