package com.app.bookai.appointment.application.service;

import com.app.bookai.appointment.domain.model.Appointment;
import com.app.bookai.appointment.domain.port.in.GetAllAppointmentForTheDateUseCase;
import com.app.bookai.appointment.domain.port.out.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GetAllAppointmentForTheDateService implements GetAllAppointmentForTheDateUseCase {

    private final AppointmentRepository appointmentRepository;

    @PreAuthorize("hasRole('OWNER')")
    @Override
    public List<Appointment> getAllAppointment(LocalDate date) {
        return appointmentRepository
                .getAllAppointmentForTheDate(date);
    }
}
