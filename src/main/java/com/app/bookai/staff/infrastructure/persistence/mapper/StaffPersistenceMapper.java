package com.app.bookai.staff.infrastructure.persistence.mapper;

import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.model.DayOff;
import com.app.bookai.staff.domain.model.WorkingHour;
import com.app.bookai.staff.domain.model.WorkingHourOverride;
import com.app.bookai.staff.infrastructure.persistence.entity.StaffEntity;
import com.app.bookai.staff.infrastructure.persistence.entity.DayOffEntity;
import com.app.bookai.staff.infrastructure.persistence.entity.WorkingHourEntity;
import com.app.bookai.staff.infrastructure.persistence.entity.WorkingHourOverrideEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface StaffPersistenceMapper {
    @Mapping(target = "id",source = "id")
    StaffEntity toBarberEntity(Staff staff);
    Staff toDomain(StaffEntity staffEntity);
    List<Staff> toDomain(List<StaffEntity> barberEntities);
    WorkingHourEntity toWorkingHourEntity(WorkingHour workingHour);
    List<WorkingHourEntity> toWorkingHourEntity(List<WorkingHour> workingHours);
    DayOffEntity toDayOffEntity(DayOff dayOff);
    WorkingHourOverrideEntity toWorkingHourOverrideEntity(WorkingHourOverride workingHourOverride);
    List<WorkingHour> toWorkingHour(List<WorkingHourEntity> workingHoursEntities);
    List<DayOff> toDayOff(List<DayOffEntity> dayOffEntities);
    List<WorkingHourOverride> toWorkingHourOverride(List<WorkingHourOverrideEntity> workingHourOverrides);
}