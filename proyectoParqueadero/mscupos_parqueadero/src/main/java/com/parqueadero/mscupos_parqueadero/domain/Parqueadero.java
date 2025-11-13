package com.parqueadero.mscupos_parqueadero.domain;

import java.util.ArrayList;
import java.util.List;

public class Parqueadero {
    private Long id;
    private String nombre;
    private List<Espacio> espacios = new ArrayList<>();

    public Parqueadero(Long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public List<Espacio> getEspacios() { return espacios; }

    public void agregarEspacio(Espacio espacio) {
        espacios.add(espacio);
    }
}
