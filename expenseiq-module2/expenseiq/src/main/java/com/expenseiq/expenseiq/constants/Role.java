package com.expenseiq.expenseiq.constants;

/**
 * Application roles used for role-based authorization.
 * Stored in the database as STRING (see {@code @Enumerated(EnumType.STRING)}
 * on {@link com.expenseiq.expenseiq.entity.User#role}) so the underlying
 * value is human-readable and safe against enum re-ordering.
 */
public enum Role {
    ROLE_USER,
    ROLE_ADMIN
}
