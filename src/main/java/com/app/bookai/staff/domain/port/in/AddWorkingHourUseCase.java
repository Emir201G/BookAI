package com.app.bookai.staff.domain.port.in;

import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.model.WorkingHour;

public interface AddWorkingHourUseCase {

    Staff addWorkingHour(String name, WorkingHour workingHour);
}
