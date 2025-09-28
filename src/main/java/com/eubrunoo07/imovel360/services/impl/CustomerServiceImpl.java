package com.eubrunoo07.imovel360.services.impl;

import com.eubrunoo07.imovel360.repositories.CustomerRepository;
import com.eubrunoo07.imovel360.services.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

}
