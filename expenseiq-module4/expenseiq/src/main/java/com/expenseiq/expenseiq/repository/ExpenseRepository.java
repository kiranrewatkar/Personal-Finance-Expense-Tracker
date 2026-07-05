package com.expenseiq.expenseiq.repository;

import com.expenseiq.expenseiq.entity.Category;
import com.expenseiq.expenseiq.entity.Expense;
import com.expenseiq.expenseiq.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Data access for {@link Expense}.
 *
 * <p>Extends {@link JpaSpecificationExecutor} in addition to {@link JpaRepository}.
 * This gives access to {@code findAll(Specification<Expense>, Pageable)} — used
 * by the Search module to compose dynamic, optional WHERE predicates (date
 * range AND/OR amount range AND/OR category AND/OR keyword) without needing a
 * hand-written query method for every possible combination of filters.</p>
 */
@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long>, JpaSpecificationExecutor<Expense> {

    Optional<Expense> findByIdAndUser(Long id, User user);

    Page<Expense> findByUser(User user, Pageable pageable);

    Page<Expense> findByUserAndExpenseDateBetween(User user, LocalDate start, LocalDate end, Pageable pageable);

    List<Expense> findByUserAndExpenseDateBetween(User user, LocalDate start, LocalDate end);

    boolean existsByCategory(Category category);

    /** Total of all expenses for a user within an inclusive date range (used by Dashboard/Analytics). */
    @Query("SELECT COALESCE(SUM(e.amount), 0) FROM Expense e " +
            "WHERE e.user = :user AND e.expenseDate BETWEEN :start AND :end")
    BigDecimal sumAmountByUserAndDateRange(@Param("user") User user,
                                            @Param("start") LocalDate start,
                                            @Param("end") LocalDate end);

    /** Total spent per category within a date range — powers "Highest Expense Category" and category reports. */
    @Query("SELECT e.category.id, e.category.name, COALESCE(SUM(e.amount), 0) " +
            "FROM Expense e WHERE e.user = :user AND e.expenseDate BETWEEN :start AND :end " +
            "GROUP BY e.category.id, e.category.name ORDER BY SUM(e.amount) DESC")
    List<Object[]> sumAmountGroupedByCategory(@Param("user") User user,
                                               @Param("start") LocalDate start,
                                               @Param("end") LocalDate end);

    /** Total spent per calendar day within a range — powers "Daily Spending" analytics. */
    @Query("SELECT e.expenseDate, COALESCE(SUM(e.amount), 0) " +
            "FROM Expense e WHERE e.user = :user AND e.expenseDate BETWEEN :start AND :end " +
            "GROUP BY e.expenseDate ORDER BY e.expenseDate ASC")
    List<Object[]> sumAmountGroupedByDate(@Param("user") User user,
                                           @Param("start") LocalDate start,
                                           @Param("end") LocalDate end);

    List<Expense> findTop5ByUserOrderByExpenseDateDescCreatedAtDesc(User user);
}
