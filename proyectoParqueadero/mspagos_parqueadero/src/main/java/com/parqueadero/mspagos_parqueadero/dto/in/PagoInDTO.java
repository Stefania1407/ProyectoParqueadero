package com.parqueadero.mspagos_parqueadero.dto.in;

public class PagoInDTO {
    private double monto;
    private String metodoPago;

    public PagoInDTO(double monto, String metodoPago) {
        this.monto = monto;
        this.metodoPago = metodoPago;
    }

    public double getMonto() {
        return monto;
    }

    public String getMetodoPago() {
        return metodoPago;
    }
}
