package com.app.bookai.staff.domain.port.in;

import com.app.bookai.staff.domain.model.WorkingHour;

import java.util.List;

public interface UpdateWorkingHourUseCase {
    List<WorkingHour> update(String name, List<WorkingHour> workingHours);
}
