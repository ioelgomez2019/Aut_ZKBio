package com.ngtest.core.constants;

public enum RutaMenu {
    INICIO("Inicio"),
    CUENTAS("Cuentas"),
    TRANSFERENCIAS("Transferencias"),
    PAGOS("Pagos"),
    PERFIL("Perfil");

    private final String etiqueta;

    RutaMenu(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }
}
