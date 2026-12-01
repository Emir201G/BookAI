package com.app.bookai.appointment.application.service;

import com.app.bookai.appointment.domain.model.Appointment;
import com.app.bookai.appointment.domain.port.in.GetAppointmentsByBarberAndDateUseCase;
import com.app.bookai.appointment.domain.port.out.AppointmentRepository;
import com.app.bookai.staff.domain.exception.NotFoundByNameException;
import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.port.out.StaffRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GetAppointmentsByBarberAndDateService implements GetAppointmentsByBarberAndDateUseCase {

    private final AppointmentRepository appointmentRepository;
    private final StaffRepository staffRepository;


    @PreAuthorize("hasRole('OWNER')")
    @Override
    public List<Appointment> getAppointmentsByBarberAndDate(String name, LocalDate date) {

        Staff staff = staffRepository.findByName(name)
                .orElseThrow(
                        () -> new NotFoundByNameException(name)
                );

        List<Appointment> appointments = appointmentRepository
                .getAppointmentsByBarberAndDate(
                        staff.getId(),
                        date
                );

        return appointments;
    }
}
