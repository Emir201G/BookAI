package com.app.bookai.staff.domain.port.in;

import com.app.bookai.staff.domain.model.WorkingHourOverride;

import java.util.List;

public interface GetWorkingHourOverridesByStaffUseCase {
    List<WorkingHourOverride> getWorkingHourOverridesByBarber(String name);
}
