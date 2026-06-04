package com.java.clases;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class CuentaPrepago extends Cuenta implements Serializable {
    private static final long serialVersionUID = 1L;
    private int numeroMinutos; 
    private List<Recarga> recargas;

    public CuentaPrepago(int idCuenta, String numeroTelefono, Cliente cliente, int numeroMinutosInicial) {
        super(idCuenta, numeroTelefono, cliente);
        this.numeroMinutos = numeroMinutosInicial;
        this.recargas = new ArrayList<>();
    }

    public long getNumeroMinutos() {
        return numeroMinutos;
    }

    public void setNumeroMinutos(int numeroMinutos) {
        this.numeroMinutos = numeroMinutos;
    }

    public List<Recarga> getRecargas() {
        return recargas;
    }

    public void setRecargas(List<Recarga> recargas) {
        this.recargas = recargas;
    }

    
    public void agregarRecarga(Recarga recarga) {
        recargas.add(recarga);
    }

    
    public void registrarLlamadaPrepago(Llamada llamada) throws IllegalArgumentException {
        int duracion = llamada.getDuracion();
        if (duracion > numeroMinutos) {
            throw new IllegalArgumentException("No hay suficientes minutos disponibles para la llamada.");
        }
       
        numeroMinutos -= duracion;
        llamadas.add(llamada);
    }

   
    @Override
    public double obtenerPagoCuenta(int anio, int mes) {
        double totalRecargas = 0.0;
        for (Recarga r : recargas) {
            LocalDate fecha = r.getFecha();
            if (fecha.getYear() == anio && fecha.getMonthValue() == mes) {
                totalRecargas += r.getValor();
            }
        }
        return totalRecargas;
    }

    @Override
    public String toString() {
        return "CuentaPrepago{" +
                "idCuenta=" + idCuenta +
                ", numeroTelefono='" + numeroTelefono + '\'' +
                ", cliente=" + cliente +
                ", numeroMinutos=" + numeroMinutos +
                ", recargas=" + recargas +
                ", llamadas=" + llamadas +
                '}';
    }
}
