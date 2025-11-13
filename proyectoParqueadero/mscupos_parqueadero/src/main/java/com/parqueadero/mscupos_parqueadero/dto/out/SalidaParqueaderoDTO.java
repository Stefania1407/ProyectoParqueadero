package com.parqueadero.mscupos_parqueadero.dto.out;

import java.util.List;

public class SalidaParqueaderoDTO {
    private Long id;
    private String nombre;
    private List<String> espacios;

    public SalidaParqueaderoDTO(Long id, String nombre, List<String> espacios) {
        this.id = id;
        this.nombre = nombre;
        this.espacios = espacios;
    }

    public SalidaParqueaderoDTO(Long id, String nombre) {
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public List<String> getEspacios() { return espacios; }
}
