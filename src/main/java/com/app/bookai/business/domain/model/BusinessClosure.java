package com.app.bookai.business.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BusinessClosure {
    private Long id;
    private LocalDate date;
    private String reason;
    private LocalDateTime createdAt;

    private void createdAt() {
        this.createdAt = LocalDateTime.now();
    }
}
