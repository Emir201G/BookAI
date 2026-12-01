
package com.app.bookai.user.application.service;

import com.app.bookai.staff.domain.port.out.StaffRepository;
import com.app.bookai.customer.domain.port.out.CustomerRepository;
import com.app.bookai.shared.enums.RoleType;
import com.app.bookai.user.domain.model.UserIdentity;
import com.app.bookai.user.domain.port.in.IdentifyUserUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class IdentifyUserService implements IdentifyUserUseCase {

    private final StaffRepository staffRepository;
    private final CustomerRepository customerRepository;

    @Value("${bookai.owner.phone-number}")
    private String ownerPhoneNumber;

    @Override
    public UserIdentity identify(String phoneNumber) {

        if (ownerPhoneNumber.equals(phoneNumber)) {
            return new UserIdentity(
                    null,
                    phoneNumber,
                    RoleType.OWNER
            );
        }

        return staffRepository.findByPhoneNumber(phoneNumber)
                .map(barber -> new UserIdentity(
                        barber.getId(),
                        barber.getPhoneNumber(),
                        RoleType.WORKER
                ))
                .orElseGet(() -> customerRepository
                        .findByPhoneNumber(phoneNumber)
                        .map(customer -> new UserIdentity(
                                customer.getId(),
                                customer.getPhoneNumber(),
                                RoleType.CUSTOMER
                        ))
                        .orElseGet(() -> new UserIdentity(
                                null,
                                phoneNumber,
                                RoleType.CUSTOMER
                        )));
    }
}
