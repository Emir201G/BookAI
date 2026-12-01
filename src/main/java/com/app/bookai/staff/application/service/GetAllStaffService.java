package com.app.bookai.staff.application.service;

import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.port.in.GetAllStaffUseCase;
import com.app.bookai.staff.domain.port.out.StaffRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class GetAllStaffService implements GetAllStaffUseCase {
    private final StaffRepository staffRepository;

    @Override
    public List<Staff> getAllBarbers() {
        return staffRepository.getAll();
    }
}
