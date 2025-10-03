package com.eubrunoo07.imovel360.dto.request;

import com.eubrunoo07.imovel360.entities.Seller;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;
import lombok.Data;
import org.hibernate.validator.constraints.br.CPF;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
public class CustomerFirstVisitRequestDTO {
    @NotBlank(message = "O nome completo do cliente é obrigatório.")
    private String fullName;
    @NotBlank(message = "O e-mail do cliente é obrigatório.")
    @Email(message = "O e-mail do cliente precisa ser válido.")
    private String email;
    @NotBlank(message = "O CPF do cliente é obrigatório.")
    @Pattern(
            regexp = "(^\\d{3}\\.\\d{3}\\.\\d{3}\\-\\d{2}$)",
            message = "O CPF do cliente precisa ser válido."
    )
    private String cpf;
    @NotBlank(message = "O RG do cliente é obrigatório.")
    @Pattern(
            regexp = "^\\d{7}$",
            message = "Formato inválido para o RG"
    )
    private String rg;
    @NotNull(message = "A renda líquida do cliente é obrigatória.")
    private BigDecimal liquidRent;
    @NotNull(message = "O crédito total do cliente é obrigatório.")
    private BigDecimal totalCredit;
    @NotNull(message = "O crédito líquido do cliente é obrigatório.")
    private BigDecimal liquidCredit;
    @NotNull(message = "O valor de cada parcela é obrigatório.")
    private BigDecimal installmentsValue;
    @JsonFormat(pattern = "dd/MM/yyyy", shape = JsonFormat.Shape.STRING)
    @NotNull(message = "A data de nascimento do cliente é obrigatória.")
    private LocalDate bornDate;
    @NotNull(message = "O vendedor responsável é obrigatório.")
    private Long sellerId;
    @NotNull(message = "O atendente responsável é obrigatório.")
    private Long attendantId;
}
