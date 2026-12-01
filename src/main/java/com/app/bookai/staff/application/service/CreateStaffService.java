package com.app.bookai.staff.application.service;

import com.app.bookai.staff.domain.exception.NameAlreadyExistsException;
import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.port.in.CreateStaffUseCase;
import com.app.bookai.staff.domain.port.out.StaffRepository;
import com.app.bookai.shared.enums.RoleType;
import com.app.bookai.shared.exception.PhoneNumberAlreadyExistsException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CreateStaffService implements CreateStaffUseCase {
    private final StaffRepository staffRepository;
    @Override
    public Staff createStaff(Staff staff) {
        if(staffRepository.existsByPhoneNumber(staff.getPhoneNumber())) {
            throw new PhoneNumberAlreadyExistsException(staff.getPhoneNumber());
        }
        if (staffRepository.existsByName(staff.getName())) {
            throw new NameAlreadyExistsException(staff.getName());
        }
        staff.setRole(RoleType.WORKER);
        staff.setCreatedAt(LocalDateTime.now());
        staff.setIsActive(true);
        return staffRepository.save(staff);
    }
}
