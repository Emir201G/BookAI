package com.app.bookai.appointment.application.service;

import com.app.bookai.appointment.application.mapper.AppointmentMapper;
import com.app.bookai.appointment.domain.model.Appointment;
import com.app.bookai.appointment.domain.port.in.GetMyAppointmentsByDateUseCase;
import com.app.bookai.appointment.domain.port.out.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GetMyAppointmentsByDateService implements GetMyAppointmentsByDateUseCase {

    private final AppointmentRepository appointmentRepository;
    private final AppointmentMapper appointmentMapper;

    @PreAuthorize("hasRole('WORKER')")
    @Override
    public List<Appointment> getMyAppointmentsByDate(Long barberId, LocalDate date) {

        return appointmentRepository
                .getAppointmentsByBarberAndDate(
                        barberId,
                        date
                );
    }
}
