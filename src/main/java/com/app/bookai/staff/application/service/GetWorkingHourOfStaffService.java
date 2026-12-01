package com.app.bookai.staff.application.service;

import com.app.bookai.staff.domain.model.WorkingHour;
import com.app.bookai.staff.domain.port.in.GetWorkingHoursByStaffUseCase;
import com.app.bookai.staff.domain.port.out.StaffRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class GetWorkingHourOfStaffService implements
        GetWorkingHoursByStaffUseCase {

    private final StaffRepository staffRepository;
    @Override
    public List<WorkingHour> getWorkingHourOfBarber(String name) {
        return staffRepository.getWorkingHours(name);
    }
}
