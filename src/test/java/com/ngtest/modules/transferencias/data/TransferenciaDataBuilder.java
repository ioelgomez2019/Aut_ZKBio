package com.ngtest.modules.transferencias.data;

import com.ngtest.modules.transferencias.constants.TipoTransferencia;
import com.ngtest.modules.transferencias.models.TransferenciaTerceros;

import java.math.BigDecimal;

public final class TransferenciaDataBuilder {

    private TransferenciaDataBuilder() {
    }

    public static TransferenciaTerceros porDefecto() {
        TransferenciaTerceros transferencia = new TransferenciaTerceros();
        transferencia.setTipoTransferencia(TipoTransferencia.TERCEROS_MISMO_BANCO);
        transferencia.setCuentaDestino("001-1234567890");
        transferencia.setMonto(new BigDecimal("25.00"));
        return transferencia;
    }
}
