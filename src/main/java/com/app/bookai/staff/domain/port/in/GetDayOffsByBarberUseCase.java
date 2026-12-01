package com.app.bookai.staff.domain.port.in;

import com.app.bookai.staff.domain.model.DayOff;

import java.util.List;

public interface GetDayOffsByBarberUseCase {
    List<DayOff> getDayOffsByBarber(String name);
}
