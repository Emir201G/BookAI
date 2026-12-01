package com.app.bookai.appointment.domain.port.in;

import com.app.bookai.appointment.domain.model.Appointment;

import java.time.LocalDate;
import java.util.List;

public interface GetMyAppointmentsByDateUseCase {
    List<Appointment> getMyAppointmentsByDate(Long barberId, LocalDate date);
}
