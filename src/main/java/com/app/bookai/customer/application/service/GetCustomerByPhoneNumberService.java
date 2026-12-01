package com.app.bookai.customer.application.service;

import com.app.bookai.customer.domain.model.Customer;
import com.app.bookai.customer.domain.port.in.GetCustomerByPhoneNumberUseCase;
import com.app.bookai.customer.domain.port.out.CustomerRepository;
import com.app.bookai.shared.exception.NotFoundByPhoneNumber;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetCustomerByPhoneNumberService implements
        GetCustomerByPhoneNumberUseCase {

    private final CustomerRepository customerRepository;
//    @PreAuthorize("hasRole('OWNER')")
    @Override
    public Customer getCustomerByPhoneNumber(String phoneNumber) {

        return customerRepository
                .findByPhoneNumber(phoneNumber)
                .orElseThrow(
                        ()-> new NotFoundByPhoneNumber(phoneNumber)
                );
    }
}
