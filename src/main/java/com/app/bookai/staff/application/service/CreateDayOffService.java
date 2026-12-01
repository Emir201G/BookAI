package com.app.bookai.staff.application.service;

import com.app.bookai.staff.domain.exception.EmptyDayOffListException;
import com.app.bookai.staff.domain.exception.NotFoundByNameException;
import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.model.DayOff;
import com.app.bookai.staff.domain.port.in.CreateDayOffUseCase;
import com.app.bookai.staff.domain.port.out.StaffRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CreateDayOffService implements CreateDayOffUseCase {
    private final StaffRepository staffRepository;


    @Override
    @Transactional
    public Staff createDayOff(List<DayOff> dayOffs, String name) {
        if (dayOffs == null || dayOffs.size() == 0) {
            throw new EmptyDayOffListException();
        }
        List<DayOff> newDayOffs = new ArrayList<>();
        newDayOffs.addAll(dayOffs);

        Staff staff = staffRepository.findByName(name)
                .orElseThrow(() -> new NotFoundByNameException(name));

        staff.setDayOffs(newDayOffs);

        return staffRepository.save(staff);
    }
}
