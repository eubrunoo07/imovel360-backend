package com.eubrunoo07.imovel360.services.impl;

import com.eubrunoo07.imovel360.entities.Customer;
import com.eubrunoo07.imovel360.entities.Document;
import com.eubrunoo07.imovel360.entities.QualityControl;
import com.eubrunoo07.imovel360.enums.DocumentType;
import com.eubrunoo07.imovel360.exceptions.CustomerNotFoundException;
import com.eubrunoo07.imovel360.repositories.CustomerRepository;
import com.eubrunoo07.imovel360.repositories.DocumentRepository;
import com.eubrunoo07.imovel360.repositories.QualityControlRepository;
import com.eubrunoo07.imovel360.services.DocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;

@Service
public class DocumentServiceImpl implements DocumentService {

    @Autowired
    private DocumentRepository documentRepository;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private QualityControlRepository qualityControlRepository;

    @Override
    public Document saveSimulationDocument(Long id, MultipartFile file){
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new CustomerNotFoundException("Cliente não encontrado: IO " + id));

        try{
            Document document = new Document();
            document.setDocumentType(DocumentType.SIMULATION_SHEET); // Enum fixo para este caso
            document.setCustomer(customer);
            document.setName(file.getOriginalFilename());
            document.setArchiveType(file.getContentType());
            document.setSize(file.getSize());
            document.setUploadDate(LocalDateTime.now());
            document.setFile(file.getBytes());

            Document documentSaved = documentRepository.save(document);

            // Associa ao Customer
            customer.getDocuments().add(documentSaved);
            customerRepository.save(customer);

            return documentSaved;

        } catch (IOException e){
            throw new RuntimeException("Erro ao salvar documento");
        }
    }

    @Override
    public Document saveContract(Long id, MultipartFile contract) throws IOException {
        if (contract == null || contract.isEmpty()) return null;

        Customer customer = customerRepository.findById(id).orElseThrow(() -> new CustomerNotFoundException("Cliente não encontrado: IO " + id));

        Document doc = Document.builder()
                .customer(customer)
                .documentType(DocumentType.CONTRACT)
                .name(contract.getOriginalFilename())
                .archiveType(contract.getContentType())
                .size(contract.getSize())
                .uploadDate(LocalDateTime.now())
                .file(contract.getBytes())
                .build();

        documentRepository.save(doc);
        customer.getDocuments().add(doc);
        customerRepository.save(customer);
        return doc;
    }

    @Override
    public Document saveValeLance(Long id, MultipartFile valeLance) throws IOException {
        if (valeLance == null || valeLance.isEmpty()) return null;

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        Document doc = Document.builder()
                .customer(customer)
                .documentType(DocumentType.VALE_LANCE)
                .name(valeLance.getOriginalFilename())
                .archiveType(valeLance.getContentType())
                .size(valeLance.getSize())
                .uploadDate(LocalDateTime.now())
                .file(valeLance.getBytes())
                .build();

        documentRepository.save(doc);
        customer.getDocuments().add(doc);
        customerRepository.save(customer);

        return doc;
    }

    @Override
    public QualityControl saveQualityControl(Long id, MultipartFile qualityControlFile) throws IOException {
        if (qualityControlFile == null || qualityControlFile.isEmpty()) return null;

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        QualityControl qc = customer.getQualityControl();
        if (qc == null) {
            qc = new QualityControl();
            qc.setCustomer(customer);
        }

        qc.setFilename(qualityControlFile.getOriginalFilename());
        qc.setContentType(qualityControlFile.getContentType());
        qc.setSize(qualityControlFile.getSize());
        qc.setUploadDate(LocalDateTime.now());
        qc.setFile(qualityControlFile.getBytes());

        qualityControlRepository.save(qc);
        customer.setQualityControl(qc);
        customerRepository.save(customer);

        return qc;
    }

    @Override
    public Document getDocumentByIdAndCustomer(Long documentId, Long customerId) {
        Document document = documentRepository.findById(documentId)
                .orElseThrow(() -> new RuntimeException("Documento não encontrado: " + documentId));

        if (!document.getCustomer().getId().equals(customerId)) {
            throw new RuntimeException("Documento não pertence a esse cliente");
        }

        return document;
    }
}
