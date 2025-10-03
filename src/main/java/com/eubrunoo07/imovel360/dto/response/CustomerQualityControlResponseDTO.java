package com.eubrunoo07.imovel360.dto.response;

import com.eubrunoo07.imovel360.entities.Customer;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class CustomerQualityControlResponseDTO {
    private Long id;
    private String audioPath;
    private String audioType;
    private Long duration;
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss", shape = JsonFormat.Shape.STRING, timezone = "America/Sao_Paulo")
    private LocalDateTime uploadDate;
}
