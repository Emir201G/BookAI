package com.app.bookai.staff.domain.port.in;

import com.app.bookai.staff.domain.model.WorkingHourOverride;

import java.time.LocalDate;

public interface UpdateWorkingHourOverrideUseCase {
    WorkingHourOverride updateWorkingHourOverride(LocalDate date, String name, WorkingHourOverride workingHourOverride);
}
