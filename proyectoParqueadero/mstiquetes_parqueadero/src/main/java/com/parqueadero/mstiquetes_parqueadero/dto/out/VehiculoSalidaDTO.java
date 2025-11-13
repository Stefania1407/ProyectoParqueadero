package com.parqueadero.mstiquetes_parqueadero.dto.out;

public class VehiculoSalidaDTO {
    private String placa;
    private String marca;
    private String color;

    public VehiculoSalidaDTO(String placa, String marca, String color) {
        this.placa = placa;
        this.marca = marca;
        this.color = color;
    }

    public String getPlaca() {
        return placa;
    }

    public String getMarca() {
        return marca;
    }

    public String getColor() {
        return color;
    }
}
