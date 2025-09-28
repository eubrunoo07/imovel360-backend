package com.eubrunoo07.imovel360.enums;

import lombok.Getter;

@Getter
public enum CustomerStatus {
    SCHEDULED("Agendado"),
    FIRST_SERVICE("Primeiro Atendimento"),
    CONTRACT_SIGNED("Contrato Assinado"),
    LOST_SALE("Venda Perdida");

    private final String status;

    CustomerStatus(String status) {
        this.status = status;
    }
}
