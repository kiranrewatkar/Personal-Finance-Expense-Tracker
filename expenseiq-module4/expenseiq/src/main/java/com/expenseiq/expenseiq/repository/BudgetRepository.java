package com.expenseiq.expenseiq.repository;

import com.expenseiq.expenseiq.entity.Budget;
import com.expenseiq.expenseiq.entity.Category;
import com.expenseiq.expenseiq.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Data access for {@link Budget}.
 *
 * <p>Note the overloaded lookups: a budget with {@code category == null}
 * represents the user's overall monthly budget, while one with a category set
 * represents a per-category budget. Both are modeled as the same entity/table.</p>
 */
@Repository
public interface BudgetRepository extends JpaRepository<Budget, Long> {

    Optional<Budget> findByIdAndUser(Long id, User user);

    List<Budget> findByUserAndMonthAndYear(User user, Integer month, Integer year);

    Optional<Budget> findByUserAndMonthAndYearAndCategoryIsNull(User user, Integer month, Integer year);

    Optional<Budget> findByUserAndMonthAndYearAndCategory(User user, Integer month, Integer year, Category category);

    boolean existsByCategory(Category category);
}
