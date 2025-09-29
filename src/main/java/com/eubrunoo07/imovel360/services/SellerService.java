package com.eubrunoo07.imovel360.services;

import aj.org.objectweb.asm.commons.Remapper;
import com.eubrunoo07.imovel360.dto.request.SellerRequestDTO;
import com.eubrunoo07.imovel360.dto.response.SellerResponseDTO;
import com.eubrunoo07.imovel360.entities.Seller;
import org.springframework.data.domain.Page;

public interface SellerService {
    Seller createSeller(SellerRequestDTO dto);
    Page<SellerResponseDTO> getAllSellers(int page, int size);
    SellerResponseDTO createResponse(Seller seller);

    Seller findById(Long id);

    Page<Seller> findBetterSeller(int page, int size);
    Page<Seller> findWorstSeller(int page, int size);

    Page<Seller> searchByName(String name, int page, int size);
    SellerResponseDTO updateName(Long id, String name);
    void deleteSeller(Long id);
}
