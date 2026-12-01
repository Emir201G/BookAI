package com.app.bookai.staff.application.service;

import com.app.bookai.staff.domain.exception.NotFoundByNameException;
import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.port.in.GetStaffByNameUseCase;
import com.app.bookai.staff.domain.port.out.StaffRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetStaffByNameService implements GetStaffByNameUseCase {

    private final StaffRepository staffRepository;

    @Override
    public Staff getBarberByName(String name) {
        return staffRepository.findByName(name)
                .orElseThrow(() ->
                        new NotFoundByNameException(name));
    }


}
