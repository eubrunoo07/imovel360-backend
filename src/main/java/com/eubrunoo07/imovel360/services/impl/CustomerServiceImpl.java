package com.eubrunoo07.imovel360.services.impl;

import com.eubrunoo07.imovel360.dto.request.CustomerFirstVisitRequestDTO;
import com.eubrunoo07.imovel360.dto.request.CustomerScheduledRequestDTO;
import com.eubrunoo07.imovel360.dto.request.CustomerScheduledSecondVisitDTO;
import com.eubrunoo07.imovel360.dto.response.CustomerResponseDTO;
import com.eubrunoo07.imovel360.dto.response.SellerResponseDTO;
import com.eubrunoo07.imovel360.entities.Customer;
import com.eubrunoo07.imovel360.entities.Seller;
import com.eubrunoo07.imovel360.enums.CustomerStatus;
import com.eubrunoo07.imovel360.exceptions.CustomerNotFoundException;
import com.eubrunoo07.imovel360.exceptions.SellerNotFoundException;
import com.eubrunoo07.imovel360.repositories.CustomerRepository;
import com.eubrunoo07.imovel360.repositories.SellerRepository;
import com.eubrunoo07.imovel360.services.CustomerService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private SellerRepository sellerRepository;

    @Override
    public Customer createScheduledCustomer(CustomerScheduledRequestDTO dto) {

        Seller seller = sellerRepository.findById(dto.getSellerId()).orElseThrow(() -> new SellerNotFoundException("Vendedor não encontrado: ID " + dto.getSellerId()));

        Customer customer = new Customer();
        BeanUtils.copyProperties(dto, customer);
        customer.setSeller(seller);
        customer.setCustomerStatus(CustomerStatus.SCHEDULED);
        customer.setRegistrationDate(LocalDateTime.now());
        customer.setFullName(dto.getName());
        customer.setScheduledDay(dto.getScheduleDay());
        customer.setScheduledTime(dto.getScheduleTime());
        customer = customerRepository.save(customer);

        //Seller
        seller.setAppointments(seller.getAppointments() + 1);
        sellerRepository.save(seller);

        return customer;
    }

    @Override
    public Customer findById(Long id) {
        return customerRepository.findById(id).orElseThrow(() -> new CustomerNotFoundException("Cliente não encontrado: IO " + id));
    }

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
    public Page<CustomerResponseDTO> getAllCustomers(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        Page<Customer> customers = customerRepository.findAll(pageRequest);

        return customers.map(this::createResponse);
    }

    @Override
    public Customer setFirstVisitAttributesToCustomer(CustomerFirstVisitRequestDTO dto, Long id) {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new CustomerNotFoundException("Cliente não encontrado: IO " + id));
        Seller seller = sellerRepository.findById(dto.getSellerId()).orElseThrow(() -> new SellerNotFoundException("Vendedor não encontrado: ID " + dto.getSellerId()));
        Seller attendant = sellerRepository.findById(dto.getAttendantId()).orElseThrow(() -> new SellerNotFoundException("Vendedor atendente não encontrado: ID " + dto.getAttendantId()));

        customer.setFullName(dto.getFullName());
        customer.setCustomerStatus(CustomerStatus.FIRST_SERVICE);
        customer.setSeller(seller);
        customer.setAttendant(attendant);
        customer.setRg(dto.getRg());
        customer.setCpf(dto.getCpf());
        customer.setEmail(dto.getEmail());
        customer.setScheduledTime(null);
        customer.setScheduledDay(null);
        customer.setBornDate(dto.getBornDate());
        customer.setLiquidCredit(dto.getLiquidCredit());
        customer.setTotalCredit(dto.getTotalCredit());
        customer.setLiquidRent(dto.getLiquidRent());
        customer.setInstallmentsValue(dto.getInstallmentsValue());

        //Attendant & Seller
        if(attendant.getId().equals(seller.getId())){
            seller.setServices(seller.getServices() + 1);
        }
        else{
            attendant.setServices(seller.getServices() + 1);
            seller.setServices(seller.getServices() + 1);
        }

        sellerRepository.save(seller);
        sellerRepository.save(attendant);

        return customerRepository.save(customer);
    }

    @Override
    public void scheduleCustomerSecondVisit(CustomerScheduledSecondVisitDTO dto, Long id) {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new CustomerNotFoundException("Cliente não encontrado: IO " + id));
        customer.setCustomerStatus(CustomerStatus.SECOND_SERVICE_SCHEDULED);
        customer.setScheduledDay(dto.getScheduleDay());
        customer.setScheduledTime(dto.getScheduleTime());
        customerRepository.save(customer);
    }

    @Override
    public CustomerResponseDTO createResponse(Customer customer) {
        return CustomerResponseDTO
                .builder()
                .id(customer.getId())
                .fullName(customer.getFullName())
                .cpf(customer.getCpf())
                .email(customer.getEmail())
                .telephone(customer.getTelephone())
                .customerStatus(customer.getCustomerStatus().getStatus())
                .registrationDate(customer.getRegistrationDate())
                .observations(customer.getObservations())
                .bornDate(customer.getBornDate())
                .scheduledDay(customer.getScheduledDay())
                .scheduledTime(customer.getScheduledTime())
                .rg(customer.getRg())
                .installmentsValue(customer.getInstallmentsValue())
                .liquidCredit(customer.getLiquidCredit())
                .liquidRent(customer.getLiquidRent())
                .totalCredit(customer.getTotalCredit())
                .seller(customer.getSeller() != null ? SellerResponseDTO.builder()
                        .id(customer.getSeller().getId())
                        .name(customer.getSeller().getName())
                        .sales(customer.getSeller().getSales())
                        .services(customer.getSeller().getServices())
                        .appointments(customer.getSeller().getAppointments())
                        .customersQuantity(customer.getSeller().getCustomers().size())
                        .build() : null)
                .attendant(customer.getAttendant() != null ? SellerResponseDTO.builder()
                        .id(customer.getAttendant().getId())
                        .name(customer.getAttendant().getName())
                        .sales(customer.getAttendant().getSales())
                        .services(customer.getAttendant().getServices())
                        .appointments(customer.getAttendant().getAppointments())
                        .customersQuantity(customer.getAttendant().getCustomers().size())
                        .build() : null)
                .build();
    }
}
