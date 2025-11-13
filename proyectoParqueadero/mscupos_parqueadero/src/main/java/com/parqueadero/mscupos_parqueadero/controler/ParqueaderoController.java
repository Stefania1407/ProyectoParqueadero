package com.parqueadero.mscupos_parqueadero.controler;

import com.parqueadero.mscupos_parqueadero.domain.Parqueadero;
import com.parqueadero.mscupos_parqueadero.dto.in.EntradaParqueaderoDTO;
import com.parqueadero.mscupos_parqueadero.dto.out.SalidaParqueaderoDTO;
import com.parqueadero.mscupos_parqueadero.service.ParqueaderoServicio;

import java.util.List;

public class ParqueaderoController {
    private ParqueaderoServicio servicio = new ParqueaderoServicio();

    public SalidaParqueaderoDTO crearParqueadero(EntradaParqueaderoDTO entrada) {
        return servicio.crearParqueadero(entrada);
    }

    public List<Parqueadero> listarParqueaderos() {
        return servicio.obtenerParqueaderos();
    }
}
