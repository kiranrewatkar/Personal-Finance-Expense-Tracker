package com.expenseiq.expenseiq.constants;

/**
 * Represents how close a {@link com.expenseiq.expenseiq.entity.Budget} is to
 * being exceeded. Computed at read-time by the Budget service (not persisted
 * as a column that needs updating on every expense insert).
 */
public enum AlertType {
    SAFE,       // < 70% of budget used
    WARNING,    // 70% - 99% of budget used
    EXCEEDED    // >= 100% of budget used
}
