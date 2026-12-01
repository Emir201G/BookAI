package com.app.bookai.staff.application.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public record CreateWorkingHourOverrideDTO(
        String reason,
        LocalDate date,
        LocalTime startTime,
        LocalTime endTime
) {
}
