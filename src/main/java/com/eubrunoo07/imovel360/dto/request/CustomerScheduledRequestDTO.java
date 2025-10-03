package com.eubrunoo07.imovel360.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import org.hibernate.validator.constraints.br.CPF;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Builder
public class CustomerScheduledRequestDTO {
    @NotBlank(message = "Nome do cliente é obrigatório")
    private String name;
    @NotBlank(message = "Telefone celular do cliente é obrigatório")
    private String telephone;
    private String observations;
    @JsonFormat(pattern = "dd/MM/yyyy", shape = JsonFormat.Shape.STRING)
    @NotNull(message = "Para agendar necessita-se de uma data específica.")
    private LocalDate scheduleDay;
    @JsonFormat(pattern = "HH:mm:ss", shape = JsonFormat.Shape.STRING)
    @NotNull(message = "Para agendar necessita-se de um horário específico.")
    private LocalTime scheduleTime;
    @NotNull(message = "A identificação do vendedor é obrigatória.")
    private Long sellerId;
}
