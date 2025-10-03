package com.eubrunoo07.imovel360.controllers;

import com.eubrunoo07.imovel360.entities.Document;
import com.eubrunoo07.imovel360.services.DocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/v1/api/realizza/imovel360/documentos")
@CrossOrigin(origins = "*")
public class DocumentController {

    @Autowired
    private DocumentService documentService;

    @PostMapping(
            value = "/{id}/simulacao/anexar",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<String> uploadSimulationDocument(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file
    ) throws IOException {
        documentService.saveSimulationDocument(id, file);
        return ResponseEntity.status(HttpStatus.OK).body("Documento de simulação salvo com sucesso.");
    }

    @PostMapping("/{id}/contrato")
    public ResponseEntity<String> uploadContract(@PathVariable Long id, @RequestPart("file") MultipartFile file) throws IOException {
        documentService.saveContract(id, file);
        return ResponseEntity.ok("Contrato salvo com sucesso");
    }

    @PostMapping("/{id}/vale-lance")
    public ResponseEntity<String> uploadValeLance(@PathVariable Long id, @RequestPart("file") MultipartFile file) throws IOException {
        documentService.saveValeLance(id, file);
        return ResponseEntity.ok("Vale lance salvo com sucesso");
    }

    @PostMapping("/{id}/controle-qualidade")
    public ResponseEntity<String> uploadQualityControl(@PathVariable Long id, @RequestPart("file") MultipartFile file) throws IOException {
        documentService.saveQualityControl(id, file);
        return ResponseEntity.ok("Controle de Qualidade salvo com sucesso");
    }

    @GetMapping("/{customerId}/documento/{documentId}")
    public ResponseEntity<byte[]> getDocument(
            @PathVariable Long customerId,
            @PathVariable Long documentId) {

        Document document = documentService.getDocumentByIdAndCustomer(documentId, customerId);

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(document.getArchiveType()))
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + document.getName() + "\"")
                .body(document.getFile());
    }

}
