package com.app.bookai.staff.application.mapper;

import com.app.bookai.staff.application.dto.*;
import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.model.DayOff;
import com.app.bookai.staff.domain.model.WorkingHour;
import com.app.bookai.staff.domain.model.WorkingHourOverride;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface StaffMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(
            target = "role",
            expression = "java(com.app.bookai.shared.enums.RoleType.WORKER)"
    )
    @Mapping(
            target = "createdAt",
            expression = "java(java.time.LocalDateTime.now())"
    )
    Staff toDomain(CreateStaffRequestDTO requestDTO);

    StaffResponseDTO toDTO(Staff staff);

    List<StaffResponseDTO> toResponseDTO(List<Staff> staff);

    Staff toDomainDayOffs(UpdateStaffRequestDTO requestDTO);

    List<DayOff> toDomainDayOffs(List<CreateDayOffDTO> requestDTO);

    List<WorkingHour> toDomainWorkingHours(List<WorkingHourRequestDTO> requestDTO);

    List<WorkingHourOverride> toDomainWorkingHourOverride(List<CreateWorkingHourOverrideDTO> requestDTO);
}