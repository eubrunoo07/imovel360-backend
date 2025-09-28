package com.eubrunoo07.imovel360.services.impl;

import com.eubrunoo07.imovel360.repositories.SellerRepository;
import com.eubrunoo07.imovel360.services.SellerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SellerServiceImpl implements SellerService {

    @Autowired
    private SellerRepository sellerRepository;

}
