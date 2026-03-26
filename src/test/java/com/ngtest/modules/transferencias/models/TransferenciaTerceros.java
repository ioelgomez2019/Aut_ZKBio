package com.ngtest.modules.transferencias.models;

import com.ngtest.modules.transferencias.constants.TipoTransferencia;

import java.math.BigDecimal;

public class TransferenciaTerceros {

    private TipoTransferencia tipoTransferencia;
    private String cuentaDestino;
    private BigDecimal monto;

    public TipoTransferencia getTipoTransferencia() {
        return tipoTransferencia;
    }

    public void setTipoTransferencia(TipoTransferencia tipoTransferencia) {
        this.tipoTransferencia = tipoTransferencia;
    }

    public String getCuentaDestino() {
        return cuentaDestino;
    }

    public void setCuentaDestino(String cuentaDestino) {
        this.cuentaDestino = cuentaDestino;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }
}
