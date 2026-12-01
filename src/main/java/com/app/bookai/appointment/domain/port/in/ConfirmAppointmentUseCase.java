package com.app.bookai.appointment.domain.port.in;

import java.time.LocalDate;
import java.time.LocalTime;

public interface ConfirmAppointmentUseCase {

    void confirmAppointment(String customerPhone, LocalDate date, LocalTime localDateTime);
}

