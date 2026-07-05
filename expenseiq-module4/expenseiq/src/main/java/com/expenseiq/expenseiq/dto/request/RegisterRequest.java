package com.expenseiq.expenseiq.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Payload for {@code POST /auth/register}.
 *
 * <p>Password strength is enforced via {@code @Pattern}: at least 8 characters,
 * one uppercase letter, one lowercase letter, one digit, and one special
 * character. {@code confirmPassword} equality is checked in the service layer
 * (cross-field validation is awkward to express with field-level annotations
 * alone) and reported as a {@code ValidationException} if mismatched.</p>
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

    @NotBlank(message = "Full name is required")
    @Size(min = 2, max = 100, message = "Full name must be between 2 and 100 characters")
    private String fullName;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be a valid email address")
    private String email;

    @NotBlank(message = "Password is required")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&#^()_+=-]).{8,}$",
            message = "Password must be at least 8 characters and include an uppercase letter, " +
                    "a lowercase letter, a digit, and a special character"
    )
    private String password;

    @NotBlank(message = "Confirm password is required")
    private String confirmPassword;
}
