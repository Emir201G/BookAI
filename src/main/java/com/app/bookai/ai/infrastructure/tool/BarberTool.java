package com.app.bookai.ai.infrastructure.tool;

import com.app.bookai.staff.domain.port.in.*;
import com.app.bookai.ai.infrastructure.tool.dto.barber.*;
import com.app.bookai.ai.infrastructure.tool.mapper.BarberToolMapper;
import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.model.DayOff;
import com.app.bookai.staff.domain.model.WorkingHour;
import com.app.bookai.staff.domain.model.WorkingHourOverride;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;


@Component
@RequiredArgsConstructor
public class BarberTool {

    private final CreateStaffUseCase createStaffUseCase;
    private final AddWorkingHourUseCase addWorkingHourUseCase;
    private final AddDayOffUseCase addDayOffUseCase;
    private final AddWorkingHourOverrideUseCase addWorkingHourOverrideUseCase;
    private final GetAllStaffUseCase getAllStaffUseCase;
    private final GetStaffByNameUseCase getStaffByNameUseCase;
    private final GetWorkingHoursByStaffUseCase getWorkingHourOfBarberUseCase;
    private final GetDayOffsByBarberUseCase getDayOffsByBarberUseCase;
    private final GetWorkingHourOverridesByStaffUseCase getWorkingHourOverridesByStaffUseCase;
    private final UpdateNameUseCase updateNameUseCase;
    private final UpdateWorkingHourUseCase updateWorkingHourUseCase;
    private final UpdateDayOffUseCase updateDayOffUseCase;
    private final UpdateWorkingHourOverrideUseCase updateWorkingHourOverrideUseCase;
    private final DeleteStaffUseCase deleteStaffUseCase;
    private final BarberToolMapper barberToolMapper;


    @Tool(description = """
            Registra un nuevo barbero en BookAi.
            Utiliza esta herramienta cuando el usuario solicite crear, registrar o agregar un nuevo barbero.
            El nombre y el número de teléfono son obligatorios.
            No utilices esta herramienta para modificar un barbero existente.
            """)
    @PreAuthorize("hasRole('OWNER')")
    public BarberToolResponse createBarber(
            @ToolParam(description = """
                    Datos del nuevo barbero.
                    Debe contener el nombre y el número de teléfono del barbero.
                    """)
            BarberToolRequest barberRequest
    ) {
        Staff staff = barberToolMapper
                .toDomainBarber(barberRequest);

        Staff createdStaff = createStaffUseCase
                .createStaff(staff);

        return barberToolMapper
                .toBarberToolResponse(createdStaff);
    }


    @Tool(description = """
            Agrega un horario de trabajo semanal a un barbero.
            Utiliza esta herramienta cuando el usuario quiera agregar un nuevo día y horario
            de trabajo sin reemplazar los horarios semanales que el barbero ya tiene configurados.
            El horario corresponde a un día de la semana y una hora de inicio y finalización.
            """)
    @PreAuthorize("hasRole('OWNER')")
    public BarberToolResponse addWorkingHour(
            @ToolParam(description = """
                    Nombre exacto del barbero al que se le agregará el horario.
                    Debe corresponder a un barbero existente en BookAi.
                    """)
            String name,

            @ToolParam(description = """
                    Horario de trabajo que se desea agregar.
                    Debe indicar el día de la semana, la hora de inicio y la hora de finalización.
                    """)
            WorkingHourToolRequest createWorkingHourRequest
    ) {
        WorkingHour workingHour = barberToolMapper
                .toDomainWorkingHour(createWorkingHourRequest);

        Staff updateStaff = addWorkingHourUseCase
                .addWorkingHour(
                        name,
                        workingHour
                );

        return barberToolMapper
                .toBarberToolResponse(updateStaff);
    }


    @Tool(description = """
            Registra un día libre para un barbero.
            Utiliza esta herramienta cuando el usuario indique que un barbero no trabajará
            en una fecha específica.
            """)
    @PreAuthorize("hasRole('OWNER')")
    public BarberToolResponse addDayOff(
            @ToolParam(description = """
                    Nombre exacto del barbero al que se le asignará el día libre.
                    Debe corresponder a un barbero existente.
                    """)
            String name,

            @ToolParam(description = """
                    Fecha y datos del día libre que se desea registrar.
                    """)
            DayOffToolRequest createDayOff
    ) {
        DayOff dayOff = barberToolMapper
                .toDomainDayOff(createDayOff);

        Staff staff = addDayOffUseCase
                .addDayOff(
                        name,
                        dayOff
                );

        return barberToolMapper
                .toBarberToolResponse(staff);
    }


    @Tool(description = """
            Registra una excepción al horario semanal habitual de un barbero para una fecha específica.
            Utiliza esta herramienta cuando el horario de un día concreto sea diferente al horario semanal normal.
            """)
    @PreAuthorize("hasRole('OWNER')")
    public BarberToolResponse addWorkingHourOverride(
            @ToolParam(description = """
                    Nombre exacto del barbero al que se aplicará la excepción de horario.
                    """)
            String name,

            @ToolParam(description = """
                    Excepción de horario que se desea registrar.
                    Debe indicar la fecha específica y el horario correspondiente.
                    """)
            WorkingHourOverrideToolRequest workingHourOverrideRequest
    ) {
        WorkingHourOverride override = barberToolMapper
                .toDomainWorkingHourOverride(
                        workingHourOverrideRequest
                );

        Staff staff = addWorkingHourOverrideUseCase
                .addWorkingHourOverride(
                        name,
                        override
                );

        return barberToolMapper
                .toBarberToolResponse(staff);
    }


    @Tool(description = """
            Obtiene todos los barberos registrados en BookAi.
            Utiliza esta herramienta cuando el usuario solicite consultar, listar o conocer
            todos los barberos disponibles.
            """)
    @PreAuthorize("hasRole('OWNER')")
    public List<BarberToolResponse> getAllBarbers() {
        List<Staff> staff = getAllStaffUseCase
                .getAllBarbers();

        return barberToolMapper
                .toBarberToolResponses(staff);
    }


    @Tool(description = """
            Obtiene todos los horarios de trabajo semanales configurados para un barbero.
            Utiliza esta herramienta cuando el usuario quiera conocer los días y horarios
            habituales en los que trabaja un barbero.
            No devuelve días libres ni excepciones de fechas específicas.
            """)
    @PreAuthorize("hasRole('OWNER')")
    public List<WorkingHoursToolResponse> getWorkingHourOfBarber(
            @ToolParam(description = """
                    Nombre exacto del barbero cuyos horarios semanales se desean consultar.
                    """)
            String name
    ) {
        List<WorkingHour> workingHours = getWorkingHourOfBarberUseCase
                .getWorkingHourOfBarber(name);

        return barberToolMapper
                .toWorkingHoursResponses(workingHours);
    }


    @Tool(description = """
            Obtiene los días libres registrados para un barbero.
            Utiliza esta herramienta cuando el usuario quiera consultar las fechas
            en las que el barbero no trabajará.
            """)
    @PreAuthorize("hasRole('OWNER')")
    public List<DayOffToolResponse> getDayOffTheBarber(
            @ToolParam(description = """
                    Nombre exacto del barbero cuyos días libres se desean consultar.
                    """)
            String name
    ) {
        List<DayOff> dayOff = getDayOffsByBarberUseCase
                .getDayOffsByBarber(name);

        return barberToolMapper
                .toDayOffResponses(dayOff);
    }


    @Tool(description = """
            Obtiene las excepciones de horario registradas para un barbero.
            Utiliza esta herramienta cuando el usuario quiera consultar cambios de horario
            aplicados a fechas específicas.
            """)
    @PreAuthorize("hasRole('OWNER')")
    public List<WorkingHourOverrideToolResponse> getWorkingHourOverrideUseCase(
            @ToolParam(description = """
                    Nombre exacto del barbero cuyas excepciones de horario se desean consultar.
                    """)
            String name
    ) {
        List<WorkingHourOverride> workingHourOverrides =
                getWorkingHourOverridesByStaffUseCase
                        .getWorkingHourOverridesByBarber(name);

        return barberToolMapper
                .toWorkingHourOverridesResponses(workingHourOverrides);
    }


    @Tool(description = """
            Actualiza el nombre de un barbero existente.
            Utiliza esta herramienta únicamente cuando el usuario solicite cambiar
            o corregir el nombre de un barbero.
            """)
    @PreAuthorize("hasRole('OWNER')")
    public BarberToolResponse updateBarberName(
            @ToolParam(description = """
                    Nombre actual y exacto del barbero que se desea modificar.
                    """)
            String name,

            @ToolParam(description = """
                    Nuevo nombre que tendrá el barbero.
                    """)
            String newName
    ) {
        Staff staff = updateNameUseCase
                .updateName(name, newName);

        return barberToolMapper
                .toBarberToolResponse(staff);
    }


//    @Tool(description = """
//            Elimina un barbero existente de BookAi.
//            Utiliza esta herramienta únicamente cuando el usuario solicite explícitamente
//            eliminar o borrar un barbero.
//            No utilices esta herramienta para modificar sus horarios.
//            """)
//    @PreAuthorize("hasRole('OWNER')")
//    public void deleteBarber(
//            @ToolParam(description = """
//                    Nombre exacto del barbero que se desea eliminar.
//                    """)
//            String name
//    ) {
//        Staff staff = getStaffByNameUseCase
//                .getBarberByName(name);
//
//        deleteStaffUseCase.delete(staff);
//    }


    @Tool(description = """
            Reemplaza la configuración completa de horarios semanales de un barbero.
            Utiliza esta herramienta cuando el usuario solicite actualizar, cambiar o modificar
            sus horarios habituales y proporcione la nueva configuración de días y horarios.
            
            La lista recibida representa la configuración FINAL de horarios del barbero.
            Los horarios que no estén incluidos en la nueva lista dejarán de formar parte
            de su horario semanal.
            
            Puede contener varios horarios para un mismo día cuando el barbero tenga
            diferentes franjas horarias durante ese día.
            """)
    @PreAuthorize("hasRole('OWNER')")
    public List<WorkingHoursToolResponse> updateWorkingHours(
            @ToolParam(description = """
                    Nombre exacto del barbero cuyos horarios semanales se desean actualizar.
                    Debe corresponder a un barbero existente.
                    """)
            String name,

            @ToolParam(description = """
                    Nueva configuración completa de horarios semanales del barbero.
                    Cada elemento debe indicar el día de la semana, la hora de inicio
                    y la hora de finalización.
                    
                    Esta lista representa los horarios FINALES que debe tener el barbero.
                    No incluya días en los que el barbero no trabajará.
                    Puede incluir más de un horario para el mismo día.
                    """)
            List<WorkingHourToolRequest> workingHourToolRequests
    ) {
        List<WorkingHour> newWorkingHours = barberToolMapper
                .toDomainWorkingHours(workingHourToolRequests);

        List<WorkingHour> workingHour = updateWorkingHourUseCase
                .update(
                        name,
                        newWorkingHours
                );

        return barberToolMapper
                .toWorkingHoursResponses(workingHour);
    }


    @Tool(description = """
            Actualiza un día libre existente de un barbero.
            Utiliza esta herramienta cuando el usuario quiera modificar los datos
            de un día libre que ya está registrado.
            """)
    @PreAuthorize("hasRole('OWNER')")
    public DayOffToolResponse updateDayOffs(
            @ToolParam(description = """
                    Nombre exacto del barbero cuyo día libre se desea modificar.
                    """)
            String name,

            @ToolParam(description = """
                    Fecha actual del día libre que se desea localizar y modificar.
                    """)
            LocalDate date,

            @ToolParam(description = """
                    Nuevos datos que tendrá el día libre después de la actualización.
                    """)
            DayOffToolRequest dayOffToolRequest
    ) {
        DayOff newDayOff = barberToolMapper
                .toDomainDayOff(dayOffToolRequest);

        DayOff dayOff = updateDayOffUseCase
                .updateDayOff(
                        name,
                        date,
                        newDayOff
                );

        return barberToolMapper
                .toDayOffToolResponse(dayOff);
    }


    @Tool(description = """
            Actualiza una excepción de horario existente para un barbero en una fecha específica.
            Utiliza esta herramienta cuando el usuario quiera modificar un cambio de horario
            que ya está registrado para una fecha determinada.
            """)
    @PreAuthorize("hasRole('OWNER')")
    public WorkingHourOverrideToolResponse updateWorkingHourOverride(
            @ToolParam(description = """
                    Nombre exacto del barbero cuya excepción de horario se desea modificar.
                    """)
            String name,

            @ToolParam(description = """
                    Fecha actual de la excepción de horario que se desea localizar y modificar.
                    """)
            LocalDate date,

            @ToolParam(description = """
                    Nuevos datos de horario que tendrá la excepción después de la actualización.
                    """)
            WorkingHourOverrideToolRequest workingHourOverrideToolRequest
    ) {
        WorkingHourOverride newOverride = barberToolMapper
                .toDomainWorkingHourOverride(
                        workingHourOverrideToolRequest
                );

        WorkingHourOverride workingHourOverride =
                updateWorkingHourOverrideUseCase
                        .updateWorkingHourOverride(
                                date,
                                name,
                                newOverride
                        );

        return barberToolMapper
                .toWorkingHourOverrideToolResponse(workingHourOverride);
    }


}