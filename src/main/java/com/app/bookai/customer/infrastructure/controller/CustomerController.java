package com.app.bookai.customer.infrastructure.controller;

import com.app.bookai.customer.application.dto.CreateCustomerRequestDTO;
import com.app.bookai.customer.application.dto.CustomerResponseDTO;
import com.app.bookai.customer.application.dto.UpdateNameRequestDTO;
import com.app.bookai.customer.application.mapper.CustomerMapper;
import com.app.bookai.customer.domain.model.Customer;
import com.app.bookai.customer.domain.port.in.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CreateCustomerUseCase createCustomerUseCase;
    private final GetAllCustomerUseCase getAllCustomerUseCase;
    private final GetCustomerByPhoneNumberUseCase getCustomerByPhoneNumberUseCase;
    private final UpdateNameCustomerUseCase updateNameCustomerUseCase;
    private final DeleteCustomerUseCase deleteCustomerUseCase;
    private final CustomerMapper customerMapper;

    @PostMapping("/create")
    public ResponseEntity<Customer> createCustomer(
            @RequestBody CreateCustomerRequestDTO
                    customerRequestDTO
    ) {
        Customer customer = customerMapper.toDomain(customerRequestDTO);

        return ResponseEntity.ok(createCustomerUseCase.createCustomer(customer));
    }

    @GetMapping("/get-all")
    public ResponseEntity<?> getAllCustomers() {
        return ResponseEntity.ok(getAllCustomerUseCase.getAllCustomers());
    }

    @GetMapping("/get-customer/{phoneNumber}")
    public ResponseEntity<Customer> getCustomerByPhoneNumber(
            @PathVariable String phoneNumber
    ) {
        return ResponseEntity.ok(getCustomerByPhoneNumberUseCase
                .getCustomerByPhoneNumber(phoneNumber));
    }

    @PostMapping("/update-name")
    public ResponseEntity<Customer> updateNameCustomer(
            @RequestBody UpdateNameRequestDTO requestDTO
    ) {
        return ResponseEntity.ok(
                updateNameCustomerUseCase
                        .updateCustomer(requestDTO)
        );
    }

    @DeleteMapping("/delete/{phoneNumber}")
    public ResponseEntity<?> deleteCustomer(
            @PathVariable String phoneNumber
    ){
        deleteCustomerUseCase.delete(phoneNumber);
        return ResponseEntity.ok("Eliminado");
    }
}
