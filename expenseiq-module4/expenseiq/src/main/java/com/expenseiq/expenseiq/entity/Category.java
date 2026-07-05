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

/**
 * A user-defined spending/income category (e.g. Food, Travel, Salary).
 *
 * <p>{@code ManyToOne} side of the {@code User 1---N Category} relationship.
 * {@code FetchType.LAZY} ensures the owning User is only loaded from the DB
 * when explicitly accessed (e.g. {@code category.getUser().getId()}), not
 * automatically every time a Category is fetched.</p>
 *
 * <p>A unique constraint on (user_id, name) prevents the same user from
 * creating two categories with an identical name, while still allowing
 * different users to each have their own "Food" category.</p>
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "categories", uniqueConstraints = {
        @UniqueConstraint(name = "uk_user_category_name", columnNames = {"user_id", "name"})
})
public class Category extends BaseEntity {

    @Column(nullable = false, length = 50)
    private String name;

    @Column(length = 255)
    private String description;

    @Column(length = 30)
    private String icon; // optional icon identifier for frontend rendering

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @ToString.Exclude
    private User user;
}
