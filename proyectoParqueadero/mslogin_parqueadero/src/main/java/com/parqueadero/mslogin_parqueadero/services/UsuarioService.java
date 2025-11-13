package com.parqueadero.mslogin_parqueadero.services;

import com.parqueadero.mslogin_parqueadero.dto.in.UsuarioRequestDTO;
import com.parqueadero.mslogin_parqueadero.dto.out.UsuarioResponseDTO;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UsuarioService {

    // Simulación de "base de datos en memoria"
    private final Map<String, String> usuariosRegistrados = new HashMap<>();

    public UsuarioResponseDTO registrarUsuario(UsuarioRequestDTO request) {
        if (usuariosRegistrados.containsKey(request.getCorreo())) {
            return new UsuarioResponseDTO(" El usuario ya existe");
        }
        usuariosRegistrados.put(request.getCorreo(), request.getPassword());
        return new UsuarioResponseDTO(" Usuario registrado con éxito");
    }

    public boolean login(String correo, String password) {
        return usuariosRegistrados.containsKey(correo) &&
                usuariosRegistrados.get(correo).equals(password);
    }
}
