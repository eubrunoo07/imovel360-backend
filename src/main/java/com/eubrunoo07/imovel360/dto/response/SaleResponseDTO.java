package com.eubrunoo07.imovel360.dto.response;

import com.eubrunoo07.imovel360.entities.Customer;
import com.eubrunoo07.imovel360.entities.Seller;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
public class SaleResponseDTO {
    private Long id;
    private CustomerResponseDTO customer;
    private String plan;
    private String administrator;
    private BigDecimal credit;
    private BigDecimal accession;
    private Integer installmentQuantity;
    private BigDecimal installmentValue;
    private LocalDate initDate;
    private SellerResponseDTO seller;
}
