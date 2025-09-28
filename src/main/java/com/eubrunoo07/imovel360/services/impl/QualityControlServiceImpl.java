package com.eubrunoo07.imovel360.services.impl;

import com.eubrunoo07.imovel360.repositories.QualityControlRepository;
import com.eubrunoo07.imovel360.services.QualityControlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class QualityControlServiceImpl implements QualityControlService {

    @Autowired
    private QualityControlRepository qualityControlRepository;

}
