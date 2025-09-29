package com.eubrunoo07.imovel360.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SellerResponseDTO {
    private Long id;
    private String name;
    private Integer sales;
    private Integer services;
    private Integer appointments;
    private Integer customersQuantity;
}
