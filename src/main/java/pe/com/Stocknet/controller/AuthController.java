package pe.com.Stocknet.controller;

import org.springframework.web.bind.annotation.*;

import pe.com.Stocknet.dto.LoginRequest;
import pe.com.Stocknet.entity.Usuario;
import pe.com.Stocknet.service.UsuarioService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:8084")
public class AuthController {

    private final UsuarioService usuarioService;

    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/register")
    public Usuario registrar(@RequestBody Usuario usuario) {
        return usuarioService.registrar(usuario);
    }

    @PostMapping("/login")
    public Usuario login(@RequestBody LoginRequest request) {
        return usuarioService.login(request.getUsername(), request.getPassword());
    }

    @GetMapping("/{username}")
    public Usuario buscar(@PathVariable String username) {
        return usuarioService.buscarPorUsername(username);
    }
}