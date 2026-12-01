package com.app.bookai.staff.application.service;

import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.model.WorkingHour;
import com.app.bookai.staff.domain.port.in.AddWorkingHourUseCase;
import com.app.bookai.staff.domain.port.out.StaffRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AddWorkingHourService implements AddWorkingHourUseCase {

    private final StaffRepository staffRepository;

    @Transactional
    @Override
    public Staff addWorkingHour(String name, WorkingHour workingHour) {

        return staffRepository.addWorkingHour(name, workingHour);
    }
}
