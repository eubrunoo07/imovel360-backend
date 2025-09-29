package com.eubrunoo07.imovel360.services.impl;

import com.eubrunoo07.imovel360.dto.request.SellerRequestDTO;
import com.eubrunoo07.imovel360.dto.response.SellerResponseDTO;
import com.eubrunoo07.imovel360.entities.Seller;
import com.eubrunoo07.imovel360.exceptions.SellerNotFoundException;
import com.eubrunoo07.imovel360.repositories.SellerRepository;
import com.eubrunoo07.imovel360.services.SellerService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SellerServiceImpl implements SellerService {

    @Autowired
    private SellerRepository sellerRepository;

    @Override
    public Seller createSeller(SellerRequestDTO dto) {
        Seller seller = new Seller();
        BeanUtils.copyProperties(dto, seller);
        seller.setServices(0);
        seller.setSales(0);
        seller.setAppointments(0);

        seller = sellerRepository.save(seller);
        return seller;
    }

    @Override
    public Page<SellerResponseDTO> getAllSellers(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        Page<Seller> sellers = sellerRepository.findAll(pageRequest);

        return sellers.map(seller -> SellerResponseDTO.builder()
                .id(seller.getId())
                .name(seller.getName())
                .sales(seller.getSales())
                .services(seller.getServices())
                .appointments(seller.getAppointments())
                .customersQuantity(seller.getCustomers().size())
                .build());
    }

    @Override
    public Seller findById(Long id) {
        return sellerRepository.findById(id).orElseThrow(() -> new SellerNotFoundException("Vendedor não encontrado: ID " + id));
    }

    @Override
    public Page<Seller> findBetterSeller(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Integer maxSales = sellerRepository.findAll(PageRequest.of(0, 1,
                        org.springframework.data.domain.Sort.by(org.springframework.data.domain.Sort.Direction.DESC, "sales")))
                .stream()
                .findFirst()
                .map(Seller::getSales)
                .orElse(0);
        return sellerRepository.findBySales(maxSales, pageable);
    }

    @Override
    public Page<Seller> findWorstSeller(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Integer minSales = sellerRepository.findAll(PageRequest.of(0, 1,
                        org.springframework.data.domain.Sort.by(Sort.Direction.ASC, "sales")))
                .stream()
                .findFirst()
                .map(Seller::getSales)
                .orElse(0);
        return sellerRepository.findBySales(minSales, pageable);
    }

    @Override
    public Page<Seller> searchByName(String name, int page, int size) {
        Seller probe = new Seller();
        probe.setName(name);

        ExampleMatcher matcher = ExampleMatcher.matching()
                .withIgnorePaths("id", "sales", "services", "appointments")
                .withMatcher("name", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase());

        Example<Seller> example = Example.of(probe, matcher);
        Pageable pageable = PageRequest.of(page, size);
        return sellerRepository.findAll(example, pageable);
    }

    @Override
    public SellerResponseDTO updateName(Long id, String name) {
        Seller seller = sellerRepository.findById(id)
                .orElseThrow(() -> new SellerNotFoundException("Vendedor não encontrado: ID " + id));

        seller.setName(name);
        Seller updated = sellerRepository.save(seller);

        return createResponse(updated);
    }

    @Override
    public void deleteSeller(Long id) {
        Seller seller = sellerRepository.findById(id)
                .orElseThrow(() -> new SellerNotFoundException("Vendedor não encontrado: ID " + id));

        sellerRepository.delete(seller);
    }

    @Override
    public SellerResponseDTO createResponse(Seller seller) {
        return SellerResponseDTO
                .builder()
                .name(seller.getName())
                .appointments(seller.getAppointments())
                .customersQuantity(seller.getCustomers().size())
                .sales(seller.getSales())
                .id(seller.getId())
                .services(seller.getServices())
                .build();
    }
}
