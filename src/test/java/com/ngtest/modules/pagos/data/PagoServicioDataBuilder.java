package com.ngtest.modules.pagos.data;

import com.ngtest.modules.pagos.constants.TipoServicio;
import com.ngtest.modules.pagos.models.PagoServicio;

import java.math.BigDecimal;

public final class PagoServicioDataBuilder {

    private PagoServicioDataBuilder() {
    }

    public static PagoServicio porDefecto() {
        PagoServicio pago = new PagoServicio();
        pago.setTipoServicio(TipoServicio.LUZ);
        pago.setNumeroSuministro("123456789");
        pago.setMonto(new BigDecimal("59.90"));
        return pago;
    }
}
