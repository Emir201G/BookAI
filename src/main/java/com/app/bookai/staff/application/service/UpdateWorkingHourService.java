package com.app.bookai.staff.application.service;

import com.app.bookai.staff.domain.exception.EmptyWorkingHourListException;
import com.app.bookai.staff.domain.exception.NotFoundByNameException;
import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.model.WorkingHour;
import com.app.bookai.staff.domain.port.in.UpdateWorkingHourUseCase;
import com.app.bookai.staff.domain.port.out.StaffRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UpdateWorkingHourService implements UpdateWorkingHourUseCase {
    private final StaffRepository staffRepository;

    @Override
    @Transactional
    public List<WorkingHour> update(String name, List<WorkingHour> workingHours) {
        if (workingHours.isEmpty()) {
            throw new EmptyWorkingHourListException();
        }
        List<WorkingHour> workingHoursCopy = new ArrayList<>(workingHours);

        Staff staff = staffRepository.findByName(name)
                .orElseThrow(
                        () -> new NotFoundByNameException(name)
                );

        staff.setWorkingHours(workingHoursCopy);

        staffRepository.save(staff);

        return workingHoursCopy;
    }
}
