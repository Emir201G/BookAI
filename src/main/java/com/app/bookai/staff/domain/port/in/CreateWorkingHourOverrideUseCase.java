package com.app.bookai.staff.domain.port.in;

import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.model.WorkingHourOverride;

import java.util.List;

public interface CreateWorkingHourOverrideUseCase {
    Staff createWorkingHourOverride(List<WorkingHourOverride> workingHourOverrides, String name);
}
