package com.app.bookai.staff.application.dto;

import java.time.LocalDate;

public record CreateDayOffDTO(
        LocalDate date,
        String reason) {
}
