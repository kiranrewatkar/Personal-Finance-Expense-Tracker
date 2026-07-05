package com.expenseiq.expenseiq.dto.response;

import com.expenseiq.expenseiq.constants.PaymentMethod;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/** Response projection for {@link com.expenseiq.expenseiq.entity.Expense}. */
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExpenseResponse {

    private Long id;
    private String title;
    private BigDecimal amount;
    private String description;
    private LocalDate expenseDate;
    private PaymentMethod paymentMethod;
    private String receiptImageUrl;
    private CategoryResponse category;
    private LocalDateTime createdAt;
}
