package com.parqueadero.mstiquetes_parqueadero.service;

import com.parqueadero.mstiquetes_parqueadero.domain.Vehiculo;
import com.parqueadero.mstiquetes_parqueadero.dto.in.VehiculoEntradaDTO;
import com.parqueadero.mstiquetes_parqueadero.dto.out.VehiculoSalidaDTO;

import java.util.HashMap;
import java.util.Map;

public class VehiculoService {
    private Map<String, Vehiculo> vehiculos = new HashMap<>();

    public VehiculoSalidaDTO registrarVehiculo(VehiculoEntradaDTO entrada) {
        Vehiculo vehiculo = new Vehiculo(
                entrada.getPlaca(),
                entrada.getMarca(),
                entrada.getColor()
        );
        vehiculos.put(vehiculo.getPlaca(), vehiculo);
        return new VehiculoSalidaDTO(
                vehiculo.getPlaca(),
                vehiculo.getMarca(),
                vehiculo.getColor()
        );
    }

    public VehiculoSalidaDTO obtenerVehiculo(String placa) {
        Vehiculo vehiculo = vehiculos.get(placa);
        if (vehiculo == null) {
            return null; // lógica simulada simple
        }
        return new VehiculoSalidaDTO(
                vehiculo.getPlaca(),
                vehiculo.getMarca(),
                vehiculo.getColor()
        );
    }
}
