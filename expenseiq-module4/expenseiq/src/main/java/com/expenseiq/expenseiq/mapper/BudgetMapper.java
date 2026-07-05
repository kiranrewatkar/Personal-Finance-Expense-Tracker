package com.expenseiq.expenseiq.mapper;

import com.expenseiq.expenseiq.dto.request.BudgetRequest;
import com.expenseiq.expenseiq.dto.response.BudgetResponse;
import com.expenseiq.expenseiq.entity.Budget;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * MapStruct mapper for {@link Budget}.
 *
 * <p>{@code toResponse} only maps the base stored fields (id, amount, month,
 * year, category). The computed usage fields ({@code spentAmount},
 * {@code remainingAmount}, {@code percentageUsed}, {@code alertType}) are
 * explicitly ignored here — {@code BudgetServiceImpl} calculates and sets them
 * afterward using live expense totals, since they don't exist on the entity at
 * all.</p>
 */
@Mapper(componentModel = "spring", uses = CategoryMapper.class)
public interface BudgetMapper {

    @Mapping(target = "spentAmount", ignore = true)
    @Mapping(target = "remainingAmount", ignore = true)
    @Mapping(target = "percentageUsed", ignore = true)
    @Mapping(target = "alertType", ignore = true)
    BudgetResponse toResponse(Budget budget);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Budget toEntity(BudgetRequest request);
}
