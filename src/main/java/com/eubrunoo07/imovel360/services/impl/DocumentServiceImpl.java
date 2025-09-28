package com.eubrunoo07.imovel360.services.impl;

import com.eubrunoo07.imovel360.repositories.DocumentRepository;
import com.eubrunoo07.imovel360.services.DocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DocumentServiceImpl implements DocumentService {

    @Autowired
    private DocumentRepository documentRepository;

}
