package com.expenseiq.expenseiq.mapper;

import com.expenseiq.expenseiq.dto.request.CategoryRequest;
import com.expenseiq.expenseiq.dto.response.CategoryResponse;
import com.expenseiq.expenseiq.entity.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper for {@link Category}.
 *
 * <p>{@code toEntity} deliberately ignores {@code id}, {@code user},
 * {@code createdAt}, {@code updatedAt} — these are set explicitly by the
 * service (the owning user comes from the authenticated principal, never from
 * client input, which prevents a user from creating a category "as" someone
 * else).</p>
 */
@Mapper(componentModel = "spring")
public interface CategoryMapper {

    CategoryResponse toResponse(Category category);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Category toEntity(CategoryRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(CategoryRequest request, @MappingTarget Category category);
}
