package com.app.bookai.ai.infrastructure.tool;

import com.app.bookai.ai.infrastructure.tool.dto.business.BusinessClosureToolResponse;
import com.app.bookai.ai.infrastructure.tool.mapper.BusinessClosureToolMapper;
import com.app.bookai.business.domain.model.BusinessClosure;
import com.app.bookai.business.domain.port.in.SuspendBusinessDayUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class BusinessClosureTool {

    private final SuspendBusinessDayUseCase suspendBusinessDayUseCase;
    private final BusinessClosureToolMapper  businessClosureToolMapper;
    @Tool(
            description = "Suspender un dia por algun motivo"   
    )
    @PreAuthorize("hasRole('OWNER')")
    public BusinessClosureToolResponse suspendBusinessDay(
            @ToolParam(description = "Fecha exacta de la suspencion del dia")
            LocalDate date,
            @ToolParam(description = "Razon de la suspencion")
            String reason
    ) {
        BusinessClosure businessClosure = suspendBusinessDayUseCase
                .cancelAppointment(
                        date,
                        reason
                );

        return businessClosureToolMapper
                .toBusinessClosureToolResponse(businessClosure);
    }
}
