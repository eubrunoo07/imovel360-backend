package com.eubrunoo07.imovel360.services;

import com.eubrunoo07.imovel360.entities.Document;
import com.eubrunoo07.imovel360.entities.QualityControl;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface DocumentService {
    Document saveSimulationDocument(Long id, MultipartFile file) throws IOException;

    Document getDocumentByIdAndCustomer(Long documentId, Long customerId);

    Document saveContract(Long id, MultipartFile contract) throws IOException;
    Document saveValeLance(Long id, MultipartFile valeLance) throws IOException;
    QualityControl saveQualityControl(Long id, MultipartFile qualityControl) throws IOException;
}
