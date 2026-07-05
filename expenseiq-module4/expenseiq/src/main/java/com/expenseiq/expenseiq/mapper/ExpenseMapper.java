package com.expenseiq.expenseiq.mapper;

import com.expenseiq.expenseiq.dto.request.ExpenseRequest;
import com.expenseiq.expenseiq.dto.response.ExpenseResponse;
import com.expenseiq.expenseiq.entity.Expense;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper for {@link Expense}.
 *
 * <p>{@code category} in the entity is a full {@link com.expenseiq.expenseiq.entity.Category}
 * object, but the incoming request only carries {@code categoryId}. MapStruct
 * cannot resolve that lookup itself (it would need a repository call), so
 * {@code category} is ignored here and set explicitly in
 * {@code ExpenseServiceImpl} after fetching+validating the Category belongs to
 * the current user. Likewise {@code user} is always taken from the security
 * context, never from the request body.</p>
 */
@Mapper(componentModel = "spring", uses = CategoryMapper.class)
public interface ExpenseMapper {

    ExpenseResponse toResponse(Expense expense);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Expense toEntity(ExpenseRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(ExpenseRequest request, @MappingTarget Expense expense);
}
