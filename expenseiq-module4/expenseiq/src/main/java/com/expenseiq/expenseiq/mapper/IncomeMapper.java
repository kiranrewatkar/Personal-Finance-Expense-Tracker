package com.expenseiq.expenseiq.mapper;

import com.expenseiq.expenseiq.dto.request.IncomeRequest;
import com.expenseiq.expenseiq.dto.response.IncomeResponse;
import com.expenseiq.expenseiq.entity.Income;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

/** MapStruct mapper for {@link Income}. */
@Mapper(componentModel = "spring")
public interface IncomeMapper {

    IncomeResponse toResponse(Income income);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Income toEntity(IncomeRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(IncomeRequest request, @MappingTarget Income income);
}
