package com.expenseiq.expenseiq.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Enables Spring Data JPA auditing so that {@code @CreatedDate} and
 * {@code @LastModifiedDate} annotations on {@link com.expenseiq.expenseiq.entity.BaseEntity}
 * are populated automatically by Spring on entity insert/update — no manual
 * timestamp assignment needed in service code.
 */
@Configuration
@EnableJpaAuditing
public class JpaAuditingConfig {
}
