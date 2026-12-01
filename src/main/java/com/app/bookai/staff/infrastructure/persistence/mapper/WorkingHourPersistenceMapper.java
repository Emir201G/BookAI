package com.app.bookai.staff.infrastructure.persistence.mapper;

import com.app.bookai.staff.domain.model.WorkingHour;
import com.app.bookai.staff.infrastructure.persistence.entity.WorkingHourEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface WorkingHourPersistenceMapper {

    @Mapping(source = "barber.id", target = "barberId")
    WorkingHour toDomain(WorkingHourEntity entity);}
