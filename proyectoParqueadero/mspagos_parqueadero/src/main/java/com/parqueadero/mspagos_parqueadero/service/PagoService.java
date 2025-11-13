package com.parqueadero.mspagos_parqueadero.service;

import com.parqueadero.mspagos_parqueadero.domain.Pago;
import com.parqueadero.mspagos_parqueadero.dto.in.PagoInDTO;
import com.parqueadero.mspagos_parqueadero.dto.out.PagoOutDTO;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class PagoService {
    private List<Pago> pagos = new ArrayList<>();

    public PagoOutDTO registrarPago(PagoInDTO pagoInDTO) {
        String id = UUID.randomUUID().toString();
        String fecha = "2025-08-31"; // fecha simulada fija

        Pago pago = new Pago(id, pagoInDTO.getMonto(), pagoInDTO.getMetodoPago(), fecha);
        pagos.add(pago);

        return new PagoOutDTO(id, pago.getMonto(), pago.getMetodoPago(), pago.getFechaPago());
    }

    public List<PagoOutDTO> listarPagos() {
        List<PagoOutDTO> lista = new ArrayList<>();
        for (Pago pago : pagos) {
            lista.add(new PagoOutDTO(
                    pago.getId(),
                    pago.getMonto(),
                    pago.getMetodoPago(),
                    pago.getFechaPago()
            ));
        }
        return lista;
    }
}
