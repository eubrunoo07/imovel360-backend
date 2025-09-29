package com.eubrunoo07.imovel360.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SellerRequestDTO {

    @NotBlank(message = "O campo 'nome' é obrigatório.")
    private String name;

}
