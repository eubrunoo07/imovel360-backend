package com.eubrunoo07.imovel360.enums;

import lombok.Getter;

@Getter
public enum DocumentType {

    SIMULATION_SHEET("Ficha de Simulação"),
    CONTRACT("Contrato"),
    VALE_LANCE("Vale-Lance");

    private final String type;

    DocumentType(String type) {
        this.type = type;
    }
}
