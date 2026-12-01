package com.app.bookai.staff.application.service;

import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.model.WorkingHourOverride;
import com.app.bookai.staff.domain.port.in.AddWorkingHourOverrideUseCase;
import com.app.bookai.staff.domain.port.out.StaffRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AddWorkingHourOverrideService implements AddWorkingHourOverrideUseCase {
    private final StaffRepository staffRepository;
    @Override
    public Staff addWorkingHourOverride(String name, WorkingHourOverride workingHourOverride) {
        return staffRepository.addWorkingHourOverride(name, workingHourOverride);
    }
}
