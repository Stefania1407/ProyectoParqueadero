package com.parqueadero.mslogin_parqueadero.dto.out;

public class UsuarioResponseDTO {
    private String mensaje;

    public UsuarioResponseDTO(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}
