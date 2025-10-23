package com.eubrunoo07.imovel360.enums;

import lombok.Getter;

@Getter
public enum Administrator {

    EVOY("Evoy Consórcios"),
    SERVOPA("Servopa Consórcios"),
    RODOBENS("Rodobens"),
    KSK("KSK Consórcios");

    private final String administrator;

    Administrator(String administrator) {
        this.administrator = administrator;
    }
}
