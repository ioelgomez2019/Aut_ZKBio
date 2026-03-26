package com.ngtest.modules.perfil.models;

import com.ngtest.modules.perfil.constants.TipoActualizacionPerfil;

public class ActualizacionPerfil {

    private TipoActualizacionPerfil tipoActualizacion;
    private String nuevoValor;

    public TipoActualizacionPerfil getTipoActualizacion() {
        return tipoActualizacion;
    }

    public void setTipoActualizacion(TipoActualizacionPerfil tipoActualizacion) {
        this.tipoActualizacion = tipoActualizacion;
    }

    public String getNuevoValor() {
        return nuevoValor;
    }

    public void setNuevoValor(String nuevoValor) {
        this.nuevoValor = nuevoValor;
    }
}
