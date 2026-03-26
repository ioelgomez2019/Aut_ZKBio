package com.ngtest.modules.cuentas.data;

import com.ngtest.modules.cuentas.constants.TipoCuenta;
import com.ngtest.modules.cuentas.models.ConsultaSaldo;

import java.math.BigDecimal;

public final class ConsultaSaldoDataBuilder {

    private ConsultaSaldoDataBuilder() {
    }

    public static ConsultaSaldo porDefecto() {
        ConsultaSaldo consulta = new ConsultaSaldo();
        consulta.setTipoCuenta(TipoCuenta.AHORROS_SOLES);
        consulta.setSaldoDisponible(new BigDecimal("1500.00"));
        return consulta;
    }
}
