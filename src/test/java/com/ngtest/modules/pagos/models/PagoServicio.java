package com.ngtest.modules.pagos.models;

import com.ngtest.modules.pagos.constants.TipoServicio;

import java.math.BigDecimal;

public class PagoServicio {

    private TipoServicio tipoServicio;
    private String numeroSuministro;
    private BigDecimal monto;

    public TipoServicio getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(TipoServicio tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public String getNumeroSuministro() {
        return numeroSuministro;
    }

    public void setNumeroSuministro(String numeroSuministro) {
        this.numeroSuministro = numeroSuministro;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }
}
