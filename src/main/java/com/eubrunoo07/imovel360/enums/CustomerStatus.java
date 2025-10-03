package com.eubrunoo07.imovel360.enums;

import lombok.Getter;

@Getter
public enum CustomerStatus {
    SCHEDULED("Agendado"),
    FIRST_VISIT_SCHEDULED("Primeira Visita Agendada"),
    FIRST_SERVICE("Primeiro Atendimento Realizado"),
    SECOND_SERVICE_SCHEDULED("Segunda Visita Agendada"),
    WAS_NOT_PRESENT("Não compareceu"),
    CONTRACT_SIGNED("Contrato Assinado"),
    LOST_SALE("Venda Perdida");

    private final String status;

    CustomerStatus(String status) {
        this.status = status;
    }
}
