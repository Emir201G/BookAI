package com.app.bookai.staff.application.service;

import com.app.bookai.shared.exception.NotFoundByPhoneNumber;
import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.port.in.DeleteStaffUseCase;
import com.app.bookai.staff.domain.port.out.StaffRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteStaffService implements DeleteStaffUseCase {
    private final StaffRepository staffRepository;

    @Override
    public void delete(String phoneNumber) {
        Staff staff = staffRepository
                .findByPhoneNumber(phoneNumber)
                .orElseThrow(
                        () -> new NotFoundByPhoneNumber(phoneNumber)
                );

        staffRepository.remove(staff);
    }
}
