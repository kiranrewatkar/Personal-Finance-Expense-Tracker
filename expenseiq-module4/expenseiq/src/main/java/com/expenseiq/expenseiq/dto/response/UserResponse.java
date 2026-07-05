package com.expenseiq.expenseiq.dto.response;

import com.expenseiq.expenseiq.constants.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Safe, public-facing projection of {@link com.expenseiq.expenseiq.entity.User}.
 * Deliberately excludes the password hash — this is the whole point of the DTO
 * pattern: the entity's sensitive field simply has no corresponding field here.
 */
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

    private Long id;
    private String fullName;
    private String email;
    private Role role;
    private String profilePictureUrl;
    private boolean active;
    private LocalDateTime createdAt;
}
