package com.expenseiq.expenseiq.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 * Base class for all JPA entities providing a surrogate primary key and
 * creation/modification audit timestamps.
 *
 * <p>{@code @MappedSuperclass} means this class is NOT itself an entity and has
 * no table of its own — its fields are inherited and mapped into the table of
 * each concrete subclass (User, Expense, Category, etc.).</p>
 *
 * <p>{@code @EntityListeners(AuditingEntityListener.class)} hooks into JPA
 * lifecycle callbacks (pre-persist / pre-update) to automatically populate
 * {@code createdAt} and {@code updatedAt} — this requires {@code @EnableJpaAuditing}
 * to be active, which is configured in {@link com.expenseiq.expenseiq.config.JpaAuditingConfig}.</p>
 */
@Getter
@Setter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
