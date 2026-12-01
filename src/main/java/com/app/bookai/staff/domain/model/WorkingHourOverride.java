package com.app.bookai.staff.domain.model;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WorkingHourOverride {
    private Long id;
    private Long barberId;
    private String reason;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
}
