package com.app.bookai.staff.application.service;

import com.app.bookai.staff.domain.exception.NotFoundByNameException;
import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.port.in.UpdateNameUseCase;
import com.app.bookai.staff.domain.port.out.StaffRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UpdateNameService implements UpdateNameUseCase {
    private final StaffRepository staffRepository;

    @Override
    @Transactional
    public Staff updateName(String name, String newName) {

        if(newName.isEmpty()){
            throw new RuntimeException("newName cannot be empty");
        }

        Staff staff = staffRepository.findByName(name)
                .orElseThrow(() -> new NotFoundByNameException(name));

        staff.updateName(newName);
        return staffRepository.save(staff);
    }
}
