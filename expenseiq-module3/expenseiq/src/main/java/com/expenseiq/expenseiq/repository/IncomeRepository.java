package com.expenseiq.expenseiq.repository;

import com.expenseiq.expenseiq.entity.Income;
import com.expenseiq.expenseiq.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

/**
 * Data access for {@link Income}.
 */
@Repository
public interface IncomeRepository extends JpaRepository<Income, Long> {

    Optional<Income> findByIdAndUser(Long id, User user);

    Page<Income> findByUser(User user, Pageable pageable);

    Page<Income> findByUserAndIncomeDateBetween(User user, LocalDate start, LocalDate end, Pageable pageable);

    @Query("SELECT COALESCE(SUM(i.amount), 0) FROM Income i " +
            "WHERE i.user = :user AND i.incomeDate BETWEEN :start AND :end")
    BigDecimal sumAmountByUserAndDateRange(@Param("user") User user,
                                            @Param("start") LocalDate start,
                                            @Param("end") LocalDate end);
}
