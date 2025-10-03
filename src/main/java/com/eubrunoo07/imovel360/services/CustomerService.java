package com.eubrunoo07.imovel360.services;

import com.eubrunoo07.imovel360.dto.request.CustomerFirstVisitRequestDTO;
import com.eubrunoo07.imovel360.dto.request.CustomerScheduledRequestDTO;
import com.eubrunoo07.imovel360.dto.request.CustomerScheduledSecondVisitDTO;
import com.eubrunoo07.imovel360.dto.response.CustomerResponseDTO;
import com.eubrunoo07.imovel360.entities.Customer;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface CustomerService {
    Customer createScheduledCustomer(@Valid CustomerScheduledRequestDTO dto);
    Page<CustomerResponseDTO> getAllCustomers(int page, int size);
    CustomerResponseDTO createResponse(Customer customer);

    Customer setFirstVisitAttributesToCustomer(@Valid CustomerFirstVisitRequestDTO dto, Long id);

    void scheduleCustomerSecondVisit(@Valid CustomerScheduledSecondVisitDTO dto, Long id);

    Customer findById(Long id);

    void registryClose(Customer customer);
}
