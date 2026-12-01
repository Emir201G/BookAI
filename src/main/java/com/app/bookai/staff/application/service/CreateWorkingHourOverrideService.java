package com.app.bookai.staff.application.service;

import com.app.bookai.staff.domain.exception.EmptyWorkingHourOverrideListException;
import com.app.bookai.staff.domain.exception.NotFoundByNameException;
import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.model.WorkingHourOverride;
import com.app.bookai.staff.domain.port.in.CreateWorkingHourOverrideUseCase;
import com.app.bookai.staff.domain.port.out.StaffRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CreateWorkingHourOverrideService implements CreateWorkingHourOverrideUseCase {
    private final StaffRepository staffRepository;

    @Override
    @Transactional
    public Staff createWorkingHourOverride(List<WorkingHourOverride> workingHourOverrides, String name) {

        if (workingHourOverrides.isEmpty()) {
            throw new EmptyWorkingHourOverrideListException();
        }
        Staff staff = staffRepository.findByName(name)
                .orElseThrow(() -> new NotFoundByNameException(name));

        staff.updateWorkingHoursOverride(workingHourOverrides);
        return staffRepository.save(staff);
    }
}
