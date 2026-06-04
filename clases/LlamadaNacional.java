package com.java.clases;

import util.Utils;

import java.io.Serializable;
import java.time.LocalDate;


public class LlamadaNacional extends Llamada implements Serializable {
    private static final long serialVersionUID = 1L;

    public LlamadaNacional(LocalDate fecha, int duracion, String telefonoDestinatario) {
        super(fecha, duracion, telefonoDestinatario);
    }

    @Override
    public void calcularValor() {
        
        this.valor = Utils.TARIFA_NACIONAL * duracion;
    }

    @Override
    public String toString() {
        return "LlamadaNacional{" +
                "fecha=" + fecha +
                ", duracion=" + duracion +
                ", telefonoDestinatario='" + telefonoDestinatario + '\'' +
                ", valor=" + valor +
                '}';
    }
}