package com.parqueadero.mspagos_parqueadero.controler;

import com.parqueadero.mspagos_parqueadero.dto.in.PagoInDTO;
import com.parqueadero.mspagos_parqueadero.dto.out.PagoOutDTO;
import com.parqueadero.mspagos_parqueadero.service.PagoService;

import java.util.List;

public class PagoController {
    private PagoService pagoService = new PagoService();

    public PagoOutDTO registrarPago(PagoInDTO pagoInDTO) {
        return pagoService.registrarPago(pagoInDTO);
    }

    public List<PagoOutDTO> listarPagos() {
        return pagoService.listarPagos();
    }
}
