package com.java.clases;

import util.Utils;

import java.io.Serializable;
import java.time.LocalDate;


public class LlamadaInternacional extends Llamada implements Serializable {
    private static final long serialVersionUID = 1L;
    private String paisDestino; 
    private String indicativo;  

    public LlamadaInternacional(LocalDate fecha, int duracion, String paisDestino, String indicativo, String numeroDestino) {
        super(fecha, duracion, indicativo + "-" + numeroDestino);
        this.paisDestino = paisDestino;
        this.indicativo = indicativo;
    }

    public String getPaisDestino() {
        return paisDestino;
    }

    public void setPaisDestino(String paisDestino) {
        this.paisDestino = paisDestino;
    }

    public String getIndicativo() {
        return indicativo;
    }

    public void setIndicativo(String indicativo) {
        this.indicativo = indicativo;
    }

    @Override
    public void calcularValor() {
       
        this.valor = Utils.TARIFA_NACIONAL * duracion * (1 + Utils.RECARGO_INTERNACIONAL);
    }

    @Override
    public String toString() {
        return "LlamadaInternacional{" +
                "fecha=" + fecha +
                ", duracion=" + duracion +
                ", paisDestino='" + paisDestino + '\'' +
                ", telefonoDestinatario='" + telefonoDestinatario + '\'' +
                ", valor=" + valor +
                '}';
    }
}
