package com.app.bookai.ai.infrastructure.tool.dto.business;

import java.time.LocalDate;

public record BusinessClosureToolRequest(
        LocalDate date,
        String reason
) {
}
