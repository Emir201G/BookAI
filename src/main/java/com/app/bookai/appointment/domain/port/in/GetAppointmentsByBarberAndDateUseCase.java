package com.app.bookai.appointment.domain.port.in;

import com.app.bookai.appointment.domain.model.Appointment;

import java.time.LocalDate;
import java.util.List;

public interface GetAppointmentsByBarberAndDateUseCase {

    List<Appointment> getAppointmentsByBarberAndDate(String name, LocalDate date);
}
