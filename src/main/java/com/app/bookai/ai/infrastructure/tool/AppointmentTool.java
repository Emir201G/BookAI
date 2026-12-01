package com.app.bookai.ai.infrastructure.tool;

import com.app.bookai.ai.infrastructure.tool.dto.appointment.AppointmentToolRequest;
import com.app.bookai.ai.infrastructure.tool.dto.appointment.AppointmentToolResponse;
import com.app.bookai.ai.infrastructure.tool.mapper.AppointmentToolMapper;
import com.app.bookai.appointment.application.dto.CreateAppointmentDTO;
import com.app.bookai.appointment.domain.model.Appointment;
import com.app.bookai.appointment.domain.port.in.*;
import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.port.out.StaffRepository;
import com.app.bookai.user.domain.model.UserIdentity;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class AppointmentTool {

    private final CreateWithoutBarberUseCase createWithoutBarberUseCase;
    private final GetAllAppointmentForTheDateUseCase getAllAppointmentForTheDateUseCase;
    private final GetAppointmentsByBarberAndDateUseCase getAppointmentsByBarberAndDateUseCase;
    private final CancelAppointmentUseCase cancelAppointmentUseCase;
    private final ConfirmAppointmentUseCase confirmAppointmentUseCase;
    private final GetMyAppointmentsByDateUseCase getMyAppointmentsByDateUseCase;
    private final StaffRepository staffRepository;
    private final AppointmentToolMapper appointmentToolMapper;


    private UserIdentity getAuthenticatedUser() {
        Authentication authentication = SecurityContextHolder
                .getContext()
                .getAuthentication();

        if (authentication == null
                || !(authentication.getPrincipal() instanceof UserIdentity userIdentity)) {
            throw new IllegalStateException(
                    "No se pudo identificar al usuario autenticado."
            );
        }

        if (userIdentity.phoneNumber() == null
                || userIdentity.phoneNumber().isBlank()) {
            throw new IllegalStateException(
                    "El usuario autenticado no tiene un teléfono registrado."
            );
        }

        return userIdentity;
    }

    @Tool(description = """
            Crear un turno/cita.
            """)
    @PreAuthorize("hasAnyRole('OWNER','WORKER','CUSTOMER')")
    public AppointmentToolResponse createAppointment(
            @ToolParam(description = "Numero del telefono o celular del cliente")
            String phoneNumber,
            @ToolParam(description = "Datos de la cita/turno")
            AppointmentToolRequest appointmentToolRequest
    ) {

        CreateAppointmentDTO createAppointmentDTO = appointmentToolMapper
                .toCreateAppointmentDTO(appointmentToolRequest);

        Appointment appointment = createWithoutBarberUseCase
                .create(
                        createAppointmentDTO,
                        phoneNumber
                );

        return appointmentToolMapper
                .toAppointmentToolResponse(appointment);
    }

    @Tool(
            description = "Obtener el listado de los turnos de una fecha en particular"
    )
    @PreAuthorize("hasRole('OWNER')")
    public List<AppointmentToolResponse> getAllAppointmentForTheDate(
            @ToolParam(description = "Fecha para obtener la lista de los turnos")
            LocalDate date
    ) {
        List<Appointment> appointments = getAllAppointmentForTheDateUseCase
                .getAllAppointment(date);

        return appointmentToolMapper
                .toAppointmentToolResponseList(appointments);
    }

    @Tool(
            description = "Obtener el listado de turnos reservados de un barbero en particular"
    )
    @PreAuthorize("hasRole('OWNER')")
    public List<AppointmentToolResponse> getAppointmentsByBarberAndDate(
            @ToolParam(
                    description = "Nombre del barbero"
            )
            String name,
            @ToolParam(
                    description = "Fecha para obtener la lista de turnos"
            )
            LocalDate date
    ) {
        List<Appointment> appointments = getAppointmentsByBarberAndDateUseCase
                .getAppointmentsByBarberAndDate(
                        name,
                        date
                );
        return appointmentToolMapper
                .toAppointmentToolResponseList(appointments);
    }

    @Tool(description = """
            Obtener los turnos del barbero autenticado
            para una fecha determinada.
            No requiere el nombre ni el teléfono del barbero.
            """)
    @PreAuthorize("hasRole('WORKER')")
    public List<AppointmentToolResponse> getMyAppointmentsByDate(
            @ToolParam(description = "Fecha de los turnos")
            LocalDate date
    ) {
        UserIdentity userIdentity = getAuthenticatedUser();

        Optional<Staff> barber = staffRepository
                .findByPhoneNumber(userIdentity.phoneNumber());

        List<Appointment> appointments = getMyAppointmentsByDateUseCase
                .getMyAppointmentsByDate(
                        barber.get().getId(),
                        date
                );

        return appointmentToolMapper
                .toAppointmentToolResponseList(appointments);
    }


    @Tool(
            description = "Confirmar cita/turno del cliente"
    )
    @PreAuthorize("hasAnyRole('OWNER','WORKER','CUSTOMER')")
    public void confirmAppointment(
            @ToolParam(description = "Numero del cliente")
            String customerPhone,
            @ToolParam(description = "Fecha del turno")
            LocalDate date,
            @ToolParam(description = "Hora del turno")
            LocalTime localDateTime
    ) {

        confirmAppointmentUseCase.confirmAppointment(
                customerPhone,
                date,
                localDateTime
        );

    }

    @Tool(
            description = "Cancelar cita/turno del cliente"
    )
    @PreAuthorize("hasAnyRole('OWNER','WORKER','CUSTOMER')")
    public void cancelAppointment(
            @ToolParam(description = "Numero del cliente")
            String customerPhone,
            @ToolParam(description = "Fecha del turno")
            LocalDate date,
            @ToolParam(description = "Hora del turno")
            LocalTime localDateTime

    ) {

        cancelAppointmentUseCase.cancelAppointment(
                customerPhone,
                date,
                localDateTime
        );
    }
}
