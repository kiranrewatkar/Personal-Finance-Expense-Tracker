package com.expenseiq.expenseiq.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/** Response projection for {@link com.expenseiq.expenseiq.entity.Income}. */
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IncomeResponse {

    private Long id;
    private String source;
    private BigDecimal amount;
    private LocalDate incomeDate;
    private String description;
    private LocalDateTime createdAt;
}
