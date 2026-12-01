package com.app.bookai.staff.domain.port.in;

import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.model.WorkingHourOverride;

public interface AddWorkingHourOverrideUseCase {
    Staff addWorkingHourOverride(String name, WorkingHourOverride workingHourOverride);
}
