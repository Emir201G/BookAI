package com.app.bookai.staff.application.service;

import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.port.in.GetBarberByPhoneNumberUseCase;
import com.app.bookai.staff.domain.port.out.StaffRepository;
import com.app.bookai.shared.exception.NotFoundByPhoneNumber;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetBarberByPhoneNumberService implements GetBarberByPhoneNumberUseCase {
    private final StaffRepository staffRepository;


    @Override
    public Staff getBarberByPhoneNumber(String phoneNumber) {
        Staff staff = staffRepository
                .findByPhoneNumber(phoneNumber)
                .orElseThrow(
                        () -> new NotFoundByPhoneNumber(phoneNumber)
                );
        return staff;
    }
}
