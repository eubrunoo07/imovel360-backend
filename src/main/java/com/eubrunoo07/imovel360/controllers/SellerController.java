package com.eubrunoo07.imovel360.controllers;

import com.eubrunoo07.imovel360.dto.request.SellerRequestDTO;
import com.eubrunoo07.imovel360.dto.response.SellerResponseDTO;
import com.eubrunoo07.imovel360.dto.update.SellerUpdateDTO;
import com.eubrunoo07.imovel360.entities.Seller;
import com.eubrunoo07.imovel360.services.SellerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/v1/api/realizza/imovel360/vendedores")
@CrossOrigin(origins = "*")
public class SellerController {
    
    @Autowired
    private SellerService sellerService;

    @PostMapping("/registrar")
    public ResponseEntity<Object> createSeller(@RequestBody@Valid SellerRequestDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(sellerService.createSeller(dto));
    }

    @GetMapping("/")
    public Page<SellerResponseDTO> getAllSellers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size){
        return sellerService.getAllSellers(page, size);
    }

    @GetMapping("/better-seller")
    public Page<SellerResponseDTO> betterSeller(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return sellerService.findBetterSeller(page, size)
                .map(sellerService::createResponse);
    }

    @GetMapping("/worst-seller")
    public Page<SellerResponseDTO> worstSeller(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return sellerService.findWorstSeller(page, size)
                .map(sellerService::createResponse);
    }

    @GetMapping("/search")
    public Page<SellerResponseDTO> searchByName(
            @RequestParam String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return sellerService.searchByName(name, page, size)
                .map(sellerService::createResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SellerResponseDTO> getSeller(@PathVariable Long id){
        Seller seller = sellerService.findById(id);
        return ResponseEntity.status(HttpStatus.OK).body(sellerService.createResponse(seller));
    }

    @PatchMapping("/{id}/editar")
    public SellerResponseDTO updateName(
            @PathVariable Long id,
            @RequestBody@Valid SellerUpdateDTO dto) {

        return sellerService.updateName(id, dto.getName());
    }

    @DeleteMapping("/{id}")
    public void deleteSeller(@PathVariable Long id) {
        sellerService.deleteSeller(id);
    }
}
