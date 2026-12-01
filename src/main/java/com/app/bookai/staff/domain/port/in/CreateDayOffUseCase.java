package com.app.bookai.staff.domain.port.in;

import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.model.DayOff;

import java.util.List;

public interface CreateDayOffUseCase {
    Staff createDayOff(List<DayOff> dayOffs, String name);
}
