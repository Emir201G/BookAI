package com.app.bookai.staff.application.service;

import com.app.bookai.staff.domain.model.DayOff;
import com.app.bookai.staff.domain.port.in.GetDayOffsByBarberUseCase;
import com.app.bookai.staff.domain.port.out.StaffRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class GetDayOffsByBarberService implements
        GetDayOffsByBarberUseCase {

    private final StaffRepository staffRepository;
    @Override
    public List<DayOff> getDayOffsByBarber(String name) {
        return staffRepository
                .getDayOffs(name);
    }
}
