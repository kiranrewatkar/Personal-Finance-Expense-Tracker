package com.expenseiq.expenseiq.mapper;

import com.expenseiq.expenseiq.dto.response.UserResponse;
import com.expenseiq.expenseiq.entity.User;
import org.mapstruct.Mapper;

/**
 * MapStruct mapper for {@link User} <-> {@link UserResponse}.
 *
 * <p>{@code @Mapper(componentModel = "spring")} tells MapStruct's annotation
 * processor to generate an implementation class ({@code UserMapperImpl})
 * annotated with {@code @Component}, so it can be constructor-injected into
 * services like any other Spring bean. No manual field-by-field copying is
 * written — MapStruct matches fields by name at compile time and generates
 * plain, fast Java code (no reflection at runtime).</p>
 *
 * <p>Note there is deliberately no {@code toEntity(UserResponse)} method —
 * responses never flow back into entities; only request DTOs do (see
 * {@code AuthServiceImpl} for how {@code RegisterRequest} becomes a
 * {@code User}, which involves password hashing and therefore isn't a plain
 * 1:1 mapping suitable for MapStruct).</p>
 */
@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponse toResponse(User user);
}
