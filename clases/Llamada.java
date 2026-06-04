package com.java.clases;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;


public abstract class Llamada implements Serializable {
    private static final long serialVersionUID = 1L;
    protected LocalDate fecha;
    protected int duracion; 
    protected String telefonoDestinatario; 
    protected double valor;

    public Llamada(LocalDate fecha, int duracion, String telefonoDestinatario) {
        this.fecha = fecha;
        this.duracion = duracion;
        this.telefonoDestinatario = telefonoDestinatario;
        this.valor = 0.0;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public String getTelefonoDestinatario() {
        return telefonoDestinatario;
    }

    public void setTelefonoDestinatario(String telefonoDestinatario) {
        this.telefonoDestinatario = telefonoDestinatario;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

   
    public abstract void calcularValor();

    @Override
    public String toString() {
        return "Llamada{" +
                "fecha=" + fecha +
                ", duracion=" + duracion +
                ", telefonoDestinatario='" + telefonoDestinatario + '\'' +
                ", valor=" + valor +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Llamada llamada = (Llamada) o;
        return duracion == llamada.duracion &&
                Objects.equals(fecha, llamada.fecha) &&
                Objects.equals(telefonoDestinatario, llamada.telefonoDestinatario);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fecha, duracion, telefonoDestinatario);
    }

	public String getIndicativo() {
		// TODO Auto-generated method stub
		return null;
	}
}
