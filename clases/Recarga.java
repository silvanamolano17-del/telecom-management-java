package com.java.clases;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;


public class Recarga implements Serializable {
    private static final long serialVersionUID = 1L;
    private LocalDate fecha;
    private long valor;

    public Recarga(LocalDate fecha, long valor) {
        this.fecha = fecha;
        this.valor = valor;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public long getValor() {
        return valor;
    }

    public void setValor(long valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return "Recarga{" +
                "fecha=" + fecha +
                ", valor=" + valor +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Recarga recarga = (Recarga) o;
        return Double.compare(recarga.valor, valor) == 0 &&
                Objects.equals(fecha, recarga.fecha);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fecha, valor);
    }
}