package com.expenseiq.expenseiq.repository;

import com.expenseiq.expenseiq.entity.Category;
import com.expenseiq.expenseiq.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Data access for {@link Category}. All lookups are scoped to a specific
 * {@link User} so one user can never read or modify another user's categories.
 */
@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    List<Category> findByUserOrderByNameAsc(User user);

    Optional<Category> findByIdAndUser(Long id, User user);

    boolean existsByUserAndNameIgnoreCase(User user, String name);

    long countByUser(User user);
}
