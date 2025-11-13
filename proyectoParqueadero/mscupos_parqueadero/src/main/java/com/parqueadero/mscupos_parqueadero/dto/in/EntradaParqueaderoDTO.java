package com.parqueadero.mscupos_parqueadero.dto.in;

public class EntradaParqueaderoDTO {
    private String nombre;
    private int cantidadEspacios;

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getCantidadEspacios() { return cantidadEspacios; }
    public void setCantidadEspacios(int cantidadEspacios) { this.cantidadEspacios = cantidadEspacios; }
}
