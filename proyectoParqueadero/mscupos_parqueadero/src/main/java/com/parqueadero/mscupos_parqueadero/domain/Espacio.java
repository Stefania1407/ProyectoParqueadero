package com.parqueadero.mscupos_parqueadero.domain;

public class Espacio {
    private Long id;
    private boolean ocupado;

    public Espacio(Long id) {
        this.id = id;
        this.ocupado = false;
    }

    public Long getId() { return id; }
    public boolean isOcupado() { return ocupado; }

    public void ocupar() { this.ocupado = true; }
    public void liberar() { this.ocupado = false; }

}
