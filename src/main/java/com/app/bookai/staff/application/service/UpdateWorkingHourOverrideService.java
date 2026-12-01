package com.app.bookai.staff.application.service;

import com.app.bookai.staff.domain.exception.EmptyWorkingHourOverrideListException;
import com.app.bookai.staff.domain.exception.NotFoundByNameException;
import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.model.WorkingHourOverride;
import com.app.bookai.staff.domain.port.in.UpdateWorkingHourOverrideUseCase;
import com.app.bookai.staff.domain.port.out.StaffRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class UpdateWorkingHourOverrideService implements UpdateWorkingHourOverrideUseCase {
    private final StaffRepository staffRepository;

    @Override
    @Transactional
    public WorkingHourOverride updateWorkingHourOverride(LocalDate date, String name, WorkingHourOverride workingHourOverride) {

        if (workingHourOverride == null) {
            throw new EmptyWorkingHourOverrideListException();
        }
        Staff staff = staffRepository.findByName(name)
                .orElseThrow(() -> new NotFoundByNameException(name));

        if(staff.getWorkingHourOverrides() != null) {
            for(WorkingHourOverride existingWorkingHourOverride : staff.getWorkingHourOverrides()) {
                if(existingWorkingHourOverride.getDate().equals(date)) {
                    staff.getWorkingHourOverrides().remove(existingWorkingHourOverride);
                    staff.getWorkingHourOverrides().add(workingHourOverride);
                    staffRepository.save(staff);
                }
            }
        }else{
            throw new EmptyWorkingHourOverrideListException();
        }
        return workingHourOverride;
    }
}
