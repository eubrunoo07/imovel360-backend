package com.eubrunoo07.imovel360.dto.request;

import com.eubrunoo07.imovel360.enums.DocumentType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DocumentRequestDTO {
    private DocumentType documentType;
    private String name;
    private String archiveType;
    private Long size;
    private String path;
}
