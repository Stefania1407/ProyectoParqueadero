package com.parqueadero.mspagos_parqueadero.domain;

public class Pago {
    private String id;
    private double monto;
    private String metodoPago;
    private String fechaPago; // simulamos la fecha como String

    public Pago(String id, double monto, String metodoPago, String fechaPago) {
        this.id = id;
        this.monto = monto;
        this.metodoPago = metodoPago;
        this.fechaPago = fechaPago;
    }

    public String getId() {
        return id;
    }

    public double getMonto() {
        return monto;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public String getFechaPago() {
        return fechaPago;
    }

}
