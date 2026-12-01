package com.app.bookai.staff.application.service;

import com.app.bookai.staff.domain.exception.NotFoundByNameException;
import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.port.in.UpdatePhoneNumberUseCase;
import com.app.bookai.staff.domain.port.out.StaffRepository;
import com.app.bookai.shared.exception.PhoneNumberAlreadyExistsException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UpdatePhoneNumberService implements UpdatePhoneNumberUseCase {
    private final StaffRepository staffRepository;

    @Override
    @Transactional
    public Staff updatePhoneNumber(String name, String newPhone) {
        if (staffRepository.existsByPhoneNumber(newPhone)) {
            throw new PhoneNumberAlreadyExistsException(newPhone);
        }
        Staff staff = staffRepository.findByName(name)
                .orElseThrow(() -> new NotFoundByNameException(name));

        staff.updatePhoneNumber(newPhone);
        return staffRepository.save(staff);
    }
}
