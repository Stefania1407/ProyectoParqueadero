package com.parqueadero.mslogin_parqueadero.controller;

import com.parqueadero.mslogin_parqueadero.dto.in.UsuarioRequestDTO;
import com.parqueadero.mslogin_parqueadero.dto.out.UsuarioResponseDTO;
import com.parqueadero.mslogin_parqueadero.services.UsuarioService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/registro")
    public UsuarioResponseDTO registrar(@RequestBody UsuarioRequestDTO request) {
        return usuarioService.registrarUsuario(request);
    }

    @PostMapping("/login")
    public String login(@RequestParam String correo, @RequestParam String password) {
        boolean acceso = usuarioService.login(correo, password);
        return acceso ? " Acceso permitido" : " Credenciales incorrectas";
    }
}
