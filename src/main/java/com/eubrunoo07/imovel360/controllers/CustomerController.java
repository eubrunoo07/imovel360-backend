package com.eubrunoo07.imovel360.controllers;

import com.eubrunoo07.imovel360.dto.request.CustomerFirstVisitRequestDTO;
import com.eubrunoo07.imovel360.dto.request.CustomerScheduledRequestDTO;
import com.eubrunoo07.imovel360.dto.request.CustomerScheduledSecondVisitDTO;
import com.eubrunoo07.imovel360.dto.response.CustomerResponseDTO;
import com.eubrunoo07.imovel360.entities.Customer;
import com.eubrunoo07.imovel360.entities.QualityControl;
import com.eubrunoo07.imovel360.services.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/api/realizza/imovel360/clientes")
@CrossOrigin(origins = "*")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping("/agendar")
    public ResponseEntity<CustomerResponseDTO> scheduleCustomer(@RequestBody@Valid CustomerScheduledRequestDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(customerService.createResponse(customerService.createScheduledCustomer(dto)));
    }

    @PostMapping("/{id}/registrar/primeira-visita")
    public ResponseEntity<CustomerResponseDTO> registryFirstVisit(@RequestBody@Valid CustomerFirstVisitRequestDTO dto, @PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(customerService.createResponse(customerService.setFirstVisitAttributesToCustomer(dto, id)));
    }

    @PostMapping("/{id}/segunda-visita")
    public ResponseEntity<String> scheduleSecondVisit(@RequestBody@Valid CustomerScheduledSecondVisitDTO dto, @PathVariable Long id){
        customerService.scheduleCustomerSecondVisit(dto, id);
        return ResponseEntity.status(HttpStatus.OK).body("Cliente agendado para segunda visita com sucesso");
    }

    @PostMapping("/{id}/registrar-fechamento")
    public ResponseEntity<String> registryClose(@PathVariable Long id){
        Customer customer = customerService.findById(id);
        customerService.registryClose(customer);
        return ResponseEntity.status(HttpStatus.OK).body("Cliente fechado com sucesso.");
    }

    @GetMapping("/")
    public Page<CustomerResponseDTO> getAllCustomers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size){
        return customerService.getAllCustomers(page, size);
    }

    @GetMapping("/{id}/controle-qualidade")
    public ResponseEntity<byte[]> getQualityControl(@PathVariable Long id) {
        Customer customer = customerService.findById(id);


        QualityControl qc = customer.getQualityControl();
        if (qc == null || qc.getFile() == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + qc.getFilename() + "\"")
                .contentType(MediaType.parseMediaType(qc.getContentType()))
                .body(qc.getFile());
    }


}
