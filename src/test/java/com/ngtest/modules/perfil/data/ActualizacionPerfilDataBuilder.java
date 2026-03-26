package com.ngtest.modules.perfil.data;

import com.ngtest.modules.perfil.constants.TipoActualizacionPerfil;
import com.ngtest.modules.perfil.models.ActualizacionPerfil;

public final class ActualizacionPerfilDataBuilder {

    private ActualizacionPerfilDataBuilder() {
    }

    public static ActualizacionPerfil correoPorDefecto() {
        ActualizacionPerfil actualizacion = new ActualizacionPerfil();
        actualizacion.setTipoActualizacion(TipoActualizacionPerfil.CORREO);
        actualizacion.setNuevoValor("cliente.app@example.com");
        return actualizacion;
    }
}
