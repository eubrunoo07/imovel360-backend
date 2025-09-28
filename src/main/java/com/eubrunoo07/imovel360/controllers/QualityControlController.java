package com.eubrunoo07.imovel360.controllers;

import com.eubrunoo07.imovel360.services.QualityControlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/api/realizza/imovel360/controle-qualidade")
@CrossOrigin(origins = "*")
public class QualityControlController {

    @Autowired
    private QualityControlService qualityControlService;

}
