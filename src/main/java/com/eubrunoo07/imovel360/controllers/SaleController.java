package com.eubrunoo07.imovel360.controllers;

import com.eubrunoo07.imovel360.entities.Customer;
import com.eubrunoo07.imovel360.services.CustomerService;
import com.eubrunoo07.imovel360.services.SaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/api/realizza/imovel360/vendas")
@CrossOrigin(origins = "*")
public class SaleController {

    @Autowired
    private SaleService saleService;
    @Autowired
    private CustomerService customerService;

    @PostMapping("/{id}/registrar-fechamento")
    public ResponseEntity<String> registryClose(@PathVariable Long id){
        Customer customer = customerService.findById(id);
        saleService.registryClose(customer);
        return ResponseEntity.status(HttpStatus.OK).body("Cliente fechado com sucesso.");
    }
}
