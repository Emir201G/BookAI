package com.app.bookai.business.application.service;


import com.app.bookai.appointment.domain.enums.AppointmentStatus;
import com.app.bookai.appointment.domain.model.Appointment;
import com.app.bookai.appointment.domain.port.out.AppointmentRepository;
import com.app.bookai.business.domain.model.BusinessClosure;
import com.app.bookai.business.domain.port.in.SuspendBusinessDayUseCase;
import com.app.bookai.business.domain.port.out.BusinessClosureRepository;
import com.app.bookai.customer.domain.model.Customer;
import com.app.bookai.customer.domain.port.out.CustomerRepository;
import com.app.bookai.whatsapp.domain.port.out.SendWhatsAppMessagePort;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


@Service
@RequiredArgsConstructor
public class SuspendBusinessDayService implements SuspendBusinessDayUseCase {

    private final BusinessClosureRepository businessClosureRepository;
    private final AppointmentRepository appointmentRepository;
    private final SendWhatsAppMessagePort sendWhatsAppMessagePort;
    private final CustomerRepository customerRepository;

    @PreAuthorize("hasRole('OWNER')")
    @Transactional
    @Override
    public BusinessClosure cancelAppointment(LocalDate date, String reason) {

        BusinessClosure businessClosure = new BusinessClosure();
        businessClosure.setDate(date);
        businessClosure.setReason(reason);
        businessClosure.setCreatedAt(LocalDateTime.now());

        businessClosureRepository.save(businessClosure);

        List<Appointment> appointments = appointmentRepository
                .getAllAppointmentForTheDate(date);

        for (Appointment appointment : appointments) {
            if (appointment.getStatus() != AppointmentStatus.CANCELLED) {

                Customer customer = customerRepository.findById(appointment.getCustomerId());
                sendWhatsAppMessagePort.sendMessage(customer.getPhoneNumber(), reason);
                appointment.setStatus(AppointmentStatus.CANCELLED);
                appointmentRepository.save(appointment);

            }
        }

        return businessClosure;
    }
}
