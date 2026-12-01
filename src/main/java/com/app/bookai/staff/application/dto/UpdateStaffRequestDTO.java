package com.app.bookai.staff.application.dto;

import com.app.bookai.staff.domain.model.WorkingHour;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record UpdateStaffRequestDTO(
        @NotBlank String name,
        @NotBlank String phoneNumber,
        @NotBlank List<WorkingHour> workingHours

) {
}
