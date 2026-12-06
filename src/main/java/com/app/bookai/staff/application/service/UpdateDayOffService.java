package com.app.bookai.staff.application.service;

import com.app.bookai.staff.domain.exception.EmptyDayOffListException;
import com.app.bookai.staff.domain.exception.NotFoundByNameException;
import com.app.bookai.staff.domain.exception.NotFundByDateException;
import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.model.DayOff;
import com.app.bookai.staff.domain.port.in.UpdateDayOffUseCase;
import com.app.bookai.staff.domain.port.out.StaffRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class UpdateDayOffService implements UpdateDayOffUseCase {
    private final StaffRepository staffRepository;

    @Override
    @Transactional
    public DayOff updateDayOff(
            String name,
            LocalDate date,
            DayOff updatedDayOff
    ) {

        Staff staff = staffRepository.findByName(name)
                .orElseThrow(
                        () -> new NotFoundByNameException(name)
                );

        if (staff.getDayOffs() == null || staff.getDayOffs().isEmpty()) {
            throw new EmptyDayOffListException();
        }

        DayOff dayOff = staff.getDayOffs()
                .stream()
                .filter(d -> d.getDate().equals(date))
                .findFirst()
                .orElseThrow(
                        () -> new NotFundByDateException(date)
                );

        dayOff.setDate(updatedDayOff.getDate());
        dayOff.setReason(updatedDayOff.getReason());

        staffRepository.save(staff);

        return dayOff;
    }
}
//