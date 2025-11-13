package com.parqueadero.mspagos_parqueadero.dto.out;

public class PagoOutDTO {
    private String id;
    private double monto;
    private String metodoPago;
    private String fechaPago;

    public PagoOutDTO(String id, double monto, String metodoPago, String fechaPago) {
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
