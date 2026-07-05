package com.expenseiq.expenseiq.repository;

import com.expenseiq.expenseiq.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Data access for {@link User}.
 *
 * <p>Spring Data JPA generates the implementation of these methods at runtime
 * purely from their names ("derived query methods") — no SQL/JPQL needs to be
 * written for simple lookups like this.</p>
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}
