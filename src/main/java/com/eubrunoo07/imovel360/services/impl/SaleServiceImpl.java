package com.eubrunoo07.imovel360.services.impl;

import com.eubrunoo07.imovel360.repositories.SaleRepository;
import com.eubrunoo07.imovel360.services.SaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SaleServiceImpl implements SaleService {

    @Autowired
    private SaleRepository saleRepository;

}
