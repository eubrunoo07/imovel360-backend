package com.eubrunoo07.imovel360.dto.request;

import com.eubrunoo07.imovel360.entities.Customer;
import com.eubrunoo07.imovel360.entities.Seller;
import com.eubrunoo07.imovel360.enums.Administrator;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
public class SaleRequestDTO {

    private Long customer;
    private String plan;
    private Administrator administrator;
    private BigDecimal credit;
    private BigDecimal accession;
    private Integer installmentQuantity;
    private BigDecimal installmentValue;
    private Long seller;

}
