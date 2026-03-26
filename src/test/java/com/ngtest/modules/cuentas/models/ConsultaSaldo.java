package com.ngtest.modules.cuentas.models;

import com.ngtest.modules.cuentas.constants.TipoCuenta;

import java.math.BigDecimal;

public class ConsultaSaldo {

    private TipoCuenta tipoCuenta;
    private BigDecimal saldoDisponible;

    public TipoCuenta getTipoCuenta() {
        return tipoCuenta;
    }

    public void setTipoCuenta(TipoCuenta tipoCuenta) {
        this.tipoCuenta = tipoCuenta;
    }

    public BigDecimal getSaldoDisponible() {
        return saldoDisponible;
    }

    public void setSaldoDisponible(BigDecimal saldoDisponible) {
        this.saldoDisponible = saldoDisponible;
    }
}
