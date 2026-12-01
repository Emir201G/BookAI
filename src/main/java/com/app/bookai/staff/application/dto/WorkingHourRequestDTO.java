package com.app.bookai.staff.application.dto;

import java.time.DayOfWeek;
import java.time.LocalTime;

public record WorkingHourRequestDTO(
        DayOfWeek dayOfWeek,
        LocalTime startTime,
        LocalTime endTime
) {
}
