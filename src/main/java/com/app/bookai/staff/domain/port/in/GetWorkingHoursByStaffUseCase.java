package com.app.bookai.staff.domain.port.in;

import com.app.bookai.staff.domain.model.WorkingHour;

import java.util.List;

public interface GetWorkingHoursByStaffUseCase {
    List<WorkingHour> getWorkingHourOfBarber(String name);
}
