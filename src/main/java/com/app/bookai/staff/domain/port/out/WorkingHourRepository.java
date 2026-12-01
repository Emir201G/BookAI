package com.app.bookai.staff.domain.port.out;

import com.app.bookai.staff.domain.model.WorkingHour;

import java.time.DayOfWeek;
import java.util.List;

public interface WorkingHourRepository {
    List<WorkingHour> findByBarberIdAndDayOfWeek(
            Long barberId,
            DayOfWeek dayOfWeek
    );
}
