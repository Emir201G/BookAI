package com.app.bookai.staff.domain.port.in;

import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.model.DayOff;

public interface AddDayOffUseCase {
    Staff addDayOff(String name, DayOff dayOff);
}
