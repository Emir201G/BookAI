package com.app.bookai.staff.domain.port.in;

import com.app.bookai.staff.domain.model.DayOff;

import java.time.LocalDate;

public interface UpdateDayOffUseCase {
    DayOff updateDayOff(String name, LocalDate date, DayOff dayOffs);
}
