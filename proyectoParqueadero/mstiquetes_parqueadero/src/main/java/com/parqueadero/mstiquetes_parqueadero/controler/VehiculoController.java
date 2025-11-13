package com.parqueadero.mstiquetes_parqueadero.controler;

import com.parqueadero.mstiquetes_parqueadero.dto.in.VehiculoEntradaDTO;
import com.parqueadero.mstiquetes_parqueadero.dto.out.VehiculoSalidaDTO;
import com.parqueadero.mstiquetes_parqueadero.service.VehiculoService;

public class VehiculoController {
    private VehiculoService service = new VehiculoService();

    public VehiculoSalidaDTO registrarVehiculo(VehiculoEntradaDTO entrada) {
        return service.registrarVehiculo(entrada);
    }

    public VehiculoSalidaDTO obtenerVehiculo(String placa) {
        return service.obtenerVehiculo(placa);
    }
}
