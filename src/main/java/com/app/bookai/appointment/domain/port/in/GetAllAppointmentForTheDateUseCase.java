package com.app.bookai.appointment.domain.port.in;

import com.app.bookai.appointment.domain.model.Appointment;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

public interface GetAllAppointmentForTheDateUseCase {

    List<Appointment> getAllAppointment(LocalDate date);
}
