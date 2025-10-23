package com.eubrunoo07.imovel360.services.impl;

import com.eubrunoo07.imovel360.dto.response.SaleResponseDTO;
import com.eubrunoo07.imovel360.entities.Customer;
import com.eubrunoo07.imovel360.entities.Sale;
import com.eubrunoo07.imovel360.entities.Seller;
import com.eubrunoo07.imovel360.enums.CustomerStatus;
import com.eubrunoo07.imovel360.repositories.SaleRepository;
import com.eubrunoo07.imovel360.repositories.SellerRepository;
import com.eubrunoo07.imovel360.services.CustomerService;
import com.eubrunoo07.imovel360.services.SaleService;
import com.eubrunoo07.imovel360.services.SellerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class SaleServiceImpl implements SaleService {

    @Autowired
    private SaleRepository saleRepository;
    @Autowired
    private SellerRepository sellerRepository;
    @Autowired
    private CustomerService customerService;
    @Autowired
    private SellerService sellerService;

    @Override
    public void registryClose(Customer customer) {
        customer.setCustomerStatus(CustomerStatus.CONTRACT_SIGNED);
        customer.setScheduledTime(null);
        customer.setScheduledDay(null);

        Seller seller = customer.getSeller();
        Seller attendant = customer.getAttendant();

        if(seller.getId().equals(attendant.getId())){
            seller.setSales(seller.getSales() + 1);
        }
        else{
            seller.setSales(seller.getSales() + 1);
            attendant.setSales(attendant.getSales() + 1);
        }

        sellerRepository.save(seller);
        sellerRepository.save(attendant);
    }

    @Override
    public Page<SaleResponseDTO> getAllSales(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        Page<Sale> sales = saleRepository.findAll(pageRequest);

        return sales.map(this::createResponse);
    }

    @Override
    public SaleResponseDTO createResponse(Sale sale) {
        return SaleResponseDTO
                .builder()
                .id(sale.getId())
                .administrator(String.valueOf(sale.getAdministrator()))
                .plan(sale.getPlan())
                .accession(sale.getAccession())
                .credit(sale.getCredit())
                .installmentQuantity(sale.getInstallmentQuantity())
                .installmentValue(sale.getInstallmentValue())
                .initDate(sale.getInitDate())
                .customer(customerService.createResponse(sale.getCustomer()))
                .seller(sellerService.createResponse(sale.getSeller()))
                .build();
    }
}
