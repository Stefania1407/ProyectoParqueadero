package com.parqueadero.mscupos_parqueadero.service;

import com.parqueadero.mscupos_parqueadero.domain.Parqueadero;
import com.parqueadero.mscupos_parqueadero.dto.in.EntradaParqueaderoDTO;
import com.parqueadero.mscupos_parqueadero.dto.out.SalidaParqueaderoDTO;

import java.util.ArrayList;
import java.util.List;

public class ParqueaderoServicio {
    private List<Parqueadero> listaParqueaderos = new ArrayList<>();
    private Long contador = 1L;

    public SalidaParqueaderoDTO crearParqueadero(EntradaParqueaderoDTO entrada) {
        Parqueadero parqueadero = new Parqueadero(contador++, entrada.getNombreParqueadero(), entrada.getCapacidad());
        listaParqueaderos.add(parqueadero);
        return new SalidaParqueaderoDTO(parqueadero.getId(),
                "Parqueadero creado con nombre: " + parqueadero.getNombre());
    }

    public List<Parqueadero> obtenerParqueaderos() {
        return listaParqueaderos;
    }
}
