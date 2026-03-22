package com.itac.wallet.dto;

import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import com.itac.wallet.entity.TranscationHistory.TransactionType;

import jakarta.validation.constraints.NotNull;   // ✅ exists
import jakarta.validation.constraints.NotBlank; // ✅ for String
import jakarta.validation.constraints.DecimalMin;


@Getter
@Setter
public class TransactionRequest {
    @NotBlank
    private String valletId;

    @NotNull
    private TransactionType operationType;

    @NotNull
    @DecimalMin(value = "0.01", message = "Amount must be greater than 0")
    private BigDecimal amount;
}