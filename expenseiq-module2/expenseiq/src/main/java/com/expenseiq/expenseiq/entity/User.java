package com.expenseiq.expenseiq.entity;

import com.expenseiq.expenseiq.constants.Role;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an application user (account holder).
 *
 * <p>Relationships:</p>
 * <ul>
 *   <li>{@code User 1---N Category} — bidirectional, cascade + orphanRemoval so
 *       deleting a user cleans up their categories, and removing a category from
 *       the collection deletes it.</li>
 *   <li>{@code User 1---N Expense / Income / Budget} — intentionally NOT mapped
 *       as collections here (unidirectional from the child side only, via
 *       {@code @ManyToOne} on Expense/Income/Budget). These tables can grow large,
 *       and eagerly-navigable collections on User encourage accidentally loading
 *       thousands of rows. Query them via their own repositories instead
 *       (e.g. {@code expenseRepository.findByUser(user, pageable)}).</li>
 * </ul>
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
public class User extends BaseEntity {

    @Column(name = "full_name", nullable = false, length = 100)
    private String fullName;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @ToString.Exclude
    @Column(nullable = false)
    private String password; // BCrypt-hashed, never exposed via DTO

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private Role role = Role.ROLE_USER;

    @Column(name = "profile_picture_url")
    private String profilePictureUrl;

    @Column(name = "is_active", nullable = false)
    @Builder.Default
    private boolean active = true;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    @ToString.Exclude
    private List<Category> categories = new ArrayList<>();
}
