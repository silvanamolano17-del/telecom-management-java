package com.java.clases;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


public abstract class Cuenta implements Serializable {
	
    private static final long serialVersionUID = 1L;
    protected int idCuenta;
    protected String numeroTelefono;
    protected Cliente cliente;
    protected List<Llamada> llamadas;

    public Cuenta(int idCuenta, String numeroTelefono, Cliente cliente) {
        this.idCuenta = idCuenta;
        this.numeroTelefono = numeroTelefono;
        this.cliente = cliente;
        this.llamadas = new ArrayList<>();
    }

    public int getIdCuenta() {
        return idCuenta;
    }

    public void setIdCuenta(int idCuenta) {
        this.idCuenta = idCuenta;
    }

    public String getNumeroTelefono() {
        return numeroTelefono;
    }

    public void setNumeroTelefono(String numeroTelefono) {
        this.numeroTelefono = numeroTelefono;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<Llamada> getLlamadas() {
        return llamadas;
    }

    public void setLlamadas(List<Llamada> llamadas) {
        this.llamadas = llamadas;
    }

    
    public void agregarLlamada(Llamada llamada) {
        llamadas.add(llamada);
    }

   
    public abstract double obtenerPagoCuenta(int anio, int mes);

    @Override
    public String toString() {
        return "Cuenta{" +
                "idCuenta=" + idCuenta +
                ", numeroTelefono='" + numeroTelefono + '\'' +
                ", cliente=" + cliente +
                ", llamadas=" + llamadas +
                '}';
    }
}
