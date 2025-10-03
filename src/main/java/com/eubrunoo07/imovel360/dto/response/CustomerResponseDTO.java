package com.eubrunoo07.imovel360.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@Builder
public class CustomerResponseDTO {
    private Long id;
    private String fullName;
    private String telephone;
    private String email;
    private String cpf;
    private String rg;
    private BigDecimal liquidRent;
    private BigDecimal totalCredit;
    private BigDecimal liquidCredit;
    private BigDecimal installmentsValue;
    @JsonFormat(pattern = "dd/MM/yyyy", shape = JsonFormat.Shape.STRING, timezone = "America/Sao_Paulo")
    private LocalDate bornDate;
    private String customerStatus;
    private String observations;
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss", shape = JsonFormat.Shape.STRING, timezone = "America/Sao_Paulo")
    private LocalDateTime registrationDate;
    private LocalDate scheduledDay;
    private LocalTime scheduledTime;
    private SellerResponseDTO seller;
    private SellerResponseDTO attendant;
}
