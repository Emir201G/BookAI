package com.app.bookai.business.domain.port.in;

import com.app.bookai.business.domain.model.BusinessClosure;

import java.time.LocalDate;

public interface SuspendBusinessDayUseCase {

    BusinessClosure cancelAppointment(LocalDate date, String reason);
}
