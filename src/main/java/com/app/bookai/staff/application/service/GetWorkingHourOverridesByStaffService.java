package com.app.bookai.staff.application.service;

import com.app.bookai.staff.domain.model.WorkingHourOverride;
import com.app.bookai.staff.domain.port.in.GetWorkingHourOverridesByStaffUseCase;
import com.app.bookai.staff.domain.port.out.StaffRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class GetWorkingHourOverridesByStaffService implements
        GetWorkingHourOverridesByStaffUseCase {

    private final StaffRepository staffRepository;
    @Override
    public List<WorkingHourOverride> getWorkingHourOverridesByBarber(String name) {
        return staffRepository
                .getWorkingHourOverride(name);
    }
}
