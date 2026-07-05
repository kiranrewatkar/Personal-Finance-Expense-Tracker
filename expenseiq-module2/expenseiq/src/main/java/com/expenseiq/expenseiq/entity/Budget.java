package com.expenseiq.expenseiq.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * A budget limit set by a user for a given month/year.
 *
 * <p>Supports two modes via a nullable {@code category} reference:</p>
 * <ul>
 *   <li>{@code category == null} → an <b>overall monthly budget</b> (total spending cap)</li>
 *   <li>{@code category != null} → a <b>category budget</b> (e.g. max ₹5000 on "Food" in July)</li>
 * </ul>
 *
 * <p>The unique constraint prevents duplicate budgets for the same
 * user + month + year + category combination (category_id being nullable in a
 * unique constraint is handled fine by MySQL — NULLs are treated as distinct,
 * so multiple overall budgets would NOT be prevented at the DB level; this is
 * additionally validated in the service layer for clarity).</p>
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "budgets", uniqueConstraints = {
        @UniqueConstraint(
                name = "uk_user_month_year_category",
                columnNames = {"user_id", "month", "year", "category_id"})
})
public class Budget extends BaseEntity {

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    /** 1-12 */
    @Column(nullable = false)
    private Integer month;

    @Column(nullable = false)
    private Integer year;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id") // nullable -> overall budget when null
    @ToString.Exclude
    private Category category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @ToString.Exclude
    private User user;
}
