package com.app.bookai.staff.application.service;

import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.model.DayOff;
import com.app.bookai.staff.domain.port.in.AddDayOffUseCase;
import com.app.bookai.staff.domain.port.out.StaffRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AddDayOffService implements AddDayOffUseCase {
    private final StaffRepository staffRepository;
    @Override
    public Staff addDayOff(String name, DayOff dayOff) {
        return staffRepository.addDayOff(name,dayOff);
    }
}
