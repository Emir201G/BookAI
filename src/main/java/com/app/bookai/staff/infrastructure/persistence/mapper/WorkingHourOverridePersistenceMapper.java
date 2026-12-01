package com.app.bookai.staff.infrastructure.persistence.mapper;

import com.app.bookai.staff.domain.model.WorkingHourOverride;
import com.app.bookai.staff.infrastructure.persistence.entity.WorkingHourOverrideEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface WorkingHourOverridePersistenceMapper {
    @Mapping(source = "barber.id", target = "barberId")
    WorkingHourOverride toDomain(WorkingHourOverrideEntity entity);

    @Mapping(target = "barber", ignore = true)
    WorkingHourOverrideEntity toEntity(WorkingHourOverride domain);
}
