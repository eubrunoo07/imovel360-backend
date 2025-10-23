package com.eubrunoo07.imovel360.services;

import com.eubrunoo07.imovel360.dto.response.SaleResponseDTO;
import com.eubrunoo07.imovel360.entities.Customer;
import com.eubrunoo07.imovel360.entities.Sale;
import org.springframework.data.domain.Page;

public interface SaleService {
    void registryClose(Customer customer);

    Page<SaleResponseDTO> getAllSales(int page, int size);

    SaleResponseDTO createResponse(Sale sale);
}