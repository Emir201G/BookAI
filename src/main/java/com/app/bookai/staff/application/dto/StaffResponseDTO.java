package com.app.bookai.staff.application.dto;

import com.app.bookai.staff.domain.model.DayOff;
import com.app.bookai.staff.domain.model.WorkingHour;
import com.app.bookai.staff.domain.model.WorkingHourOverride;

import java.util.List;

public record StaffResponseDTO(
        Long id,
        String name,
        String phoneNumber,
        boolean isActive,
        List<WorkingHour> workingHours,
        List<DayOff> dayOffs,
        List<WorkingHourOverride> workingHourOverrides
) {
}
