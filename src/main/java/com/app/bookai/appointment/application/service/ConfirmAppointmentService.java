package com.app.bookai.appointment.application.service;

import com.app.bookai.appointment.domain.enums.AppointmentStatus;
import com.app.bookai.appointment.domain.model.Appointment;
import com.app.bookai.appointment.domain.port.in.ConfirmAppointmentUseCase;
import com.app.bookai.appointment.domain.port.out.AppointmentRepository;
import com.app.bookai.customer.domain.model.Customer;
import com.app.bookai.customer.domain.port.out.CustomerRepository;
import com.app.bookai.shared.exception.NotFoundByPhoneNumber;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;

@Service
@RequiredArgsConstructor
public class ConfirmAppointmentService implements ConfirmAppointmentUseCase {

    private final AppointmentRepository appointmentRepository;
    private final CustomerRepository customerRepository;

    @PreAuthorize("hasAnyRole('OWNER','WORKER','CUSTOMER')")
    @Transactional
    @Override
    public void confirmAppointment(String customerPhone, LocalDate date, LocalTime localDateTime) {


        Customer customer = customerRepository.findByPhoneNumber(customerPhone)
                .orElseThrow(
                        () -> new NotFoundByPhoneNumber(customerPhone)
                );

        Appointment appointment = appointmentRepository.findById(customer.getId())
                .orElseThrow(
                        () -> new RuntimeException("Appointment not found")
                );

        appointment.setStatus(AppointmentStatus.CONFIRMED);

        appointmentRepository.save(appointment);
    }
}
