package com.java.clases;

import java.io.Serializable;
import java.time.LocalDate;


public class CuentaPostpago extends Cuenta implements Serializable {
    private static final long serialVersionUID = 1L;
    private double cargoFijo; 

    public CuentaPostpago(int idNuevo, String numeroTelefono, Cliente cliente, double cargoFijoInicial) {
        super(idNuevo, numeroTelefono, cliente);
        this.cargoFijo = cargoFijoInicial;
    }

    public double getCargoFijo() {
        return cargoFijo;
    }

    public void setCargoFijo(double cargoFijo) {
        this.cargoFijo = cargoFijo;
    }

    
    public void registrarLlamadaPostpago(Llamada llamada) {
        llamadas.add(llamada);
    }

   
    @Override
    public double obtenerPagoCuenta(int anio, int mes) {
        double totalLlamadasInternacionales = 0.0;
        for (Llamada l : llamadas) {
            LocalDate fecha = l.getFecha();
            if (fecha.getYear() == anio && fecha.getMonthValue() == mes) {
                if (l instanceof LlamadaInternacional) {
                    totalLlamadasInternacionales += l.getValor();
                }
            }
        }
        return cargoFijo + totalLlamadasInternacionales;
    }

    @Override
    public String toString() {
        return "CuentaPostpago{" +
                "idCuenta=" + idCuenta +
                ", numeroTelefono='" + numeroTelefono + '\'' +
                ", cliente=" + cliente +
                ", cargoFijo=" + cargoFijo +
                ", llamadas=" + llamadas +
                '}';
    }
}