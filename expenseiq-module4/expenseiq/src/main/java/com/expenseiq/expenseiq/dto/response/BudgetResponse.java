package com.expenseiq.expenseiq.dto.response;

import com.expenseiq.expenseiq.constants.AlertType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * Response projection for {@link com.expenseiq.expenseiq.entity.Budget}.
 *
 * <p>{@code spentAmount}, {@code remainingAmount}, {@code percentageUsed}, and
 * {@code alertType} are NOT stored columns — they're computed on-the-fly in
 * {@code BudgetServiceImpl} by summing actual expenses against the budget
 * amount, then set on this DTO after MapStruct maps the base fields. This
 * keeps the budget "limit" (source of truth) separate from the "usage"
 * (derived, always fresh, never stale).</p>
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BudgetResponse {

    private Long id;
    private BigDecimal amount;
    private Integer month;
    private Integer year;
    private CategoryResponse category; // null => overall monthly budget

    private BigDecimal spentAmount;
    private BigDecimal remainingAmount;
    private Double percentageUsed;
    private AlertType alertType;
}
