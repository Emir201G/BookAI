package com.app.bookai.ai.infrastructure.tool;

import com.app.bookai.ai.infrastructure.tool.dto.customer.CustomerToolResponse;
import com.app.bookai.ai.infrastructure.tool.mapper.CustomerToolMapper;
import com.app.bookai.customer.application.dto.UpdateNameRequestDTO;
import com.app.bookai.customer.domain.model.Customer;
import com.app.bookai.customer.domain.port.in.*;
import com.app.bookai.customer.domain.port.out.CustomerRepository;
import com.app.bookai.shared.enums.RoleType;
import com.app.bookai.user.domain.model.UserIdentity;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class CustomerTool {

    private final CreateCustomerUseCase createCustomerUseCase;
    private final GetAllCustomerUseCase getAllCustomerUseCase;
    private final GetCustomerByPhoneNumberUseCase getCustomerByPhoneNumberUseCase;
    private final DeleteCustomerUseCase deleteCustomerUseCase;
    private final UpdateNameCustomerUseCase updateNameCustomerUseCase;
    private final CustomerRepository customerRepository;
    private final CustomerToolMapper customerToolMapper;


    private UserIdentity getAuthenticatedUser() {
        Authentication authentication = SecurityContextHolder
                .getContext()
                .getAuthentication();

        if (authentication == null
                || !(authentication.getPrincipal() instanceof UserIdentity userIdentity)) {
            throw new IllegalStateException(
                    "No se pudo identificar al usuario autenticado."
            );
        }

        if (userIdentity.phoneNumber() == null
                || userIdentity.phoneNumber().isBlank()) {
            throw new IllegalStateException(
                    "El usuario autenticado no tiene un teléfono registrado."
            );
        }

        return userIdentity;
    }


    @Tool(description = """
            Registrar al cliente que está conversando por WhatsApp.
            El teléfono se obtiene de la identidad autenticada.
            No solicitar el teléfono al cliente.
            Recibir el nombre y registrar la ficha si todavía no existe.
            """)
//    @PreAuthorize("hasRole('CUSTOMER')")
    public CustomerToolResponse createCustomer(
            @ToolParam(description = "Nombre del cliente")
            String name
    ) {
        UserIdentity userIdentity = getAuthenticatedUser();
        String phoneNumber = userIdentity.phoneNumber();

        var existingCustomer = customerRepository.findByPhoneNumber(phoneNumber);

        if (existingCustomer.isPresent()) {
            throw new IllegalStateException(
                    "El cliente ya tiene una ficha registrada. "
                            + "No se debe crear otra."
            );
        }

        Customer customer = new Customer(
                null,
                name,
                phoneNumber,
                RoleType.CUSTOMER,
                LocalDateTime.now(),
                null
        );

        Customer savedCustomer =
                createCustomerUseCase.createCustomer(customer);

        return customerToolMapper.toDomainCustomerToolResponse(savedCustomer);
    }


    @Tool(description = """
            Obtener toda las lista de los clientes.
            """)
//    @PreAuthorize("hasAnyRole('WORKER','OWNER')")
    public List<CustomerToolResponse> getAllCustomers() {
        List<Customer> customers = getAllCustomerUseCase
                .getAllCustomers();

        return customerToolMapper
                .toDomainCustomerToolResponseList(customers);
    }

    @Tool(description = """
            Buscar un cliente por su numero
            """)
//    @PreAuthorize("hasRole('OWNER')")
    public CustomerToolResponse getCustomer(
            @ToolParam(description = """
                    Numero del cliente
                    """)
            String phoneNumber
    ) {

        Customer customer = getCustomerByPhoneNumberUseCase
                .getCustomerByPhoneNumber(phoneNumber);

        return customerToolMapper
                .toDomainCustomerToolResponse(customer);
    }

    @Tool(description = """
            Eliminar un cliente del sistema bookai, con el numero de celular
            """)
//    @PreAuthorize("hasRole('OWNER')")
    public void deleteCustomer(
            @ToolParam(description = """
                    Numero del cliente
                    """)
            String phoneNumber
    ) {
        deleteCustomerUseCase.delete(phoneNumber);
    }


    @Tool(description = """
            Actualizar el nombre del cliente que está conversando
            por WhatsApp cuando ya existe en el sistema y su nombre
            está vacío. El teléfono se obtiene de su identidad
            autenticada.
            """)
//    @PreAuthorize("hasRole('CUSTOMER')")
    public CustomerToolResponse updateName(
            @ToolParam(description = "Nombre del cliente")
            String name
    ) {
        UserIdentity userIdentity = getAuthenticatedUser();

        UpdateNameRequestDTO requestDTO =
                new UpdateNameRequestDTO(
                        userIdentity.phoneNumber(),
                        name
                );

        Customer customer =
                updateNameCustomerUseCase.updateCustomer(requestDTO);

        return customerToolMapper
                .toDomainCustomerToolResponse(customer);
    }


}
