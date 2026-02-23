package pe.com.Stocknet.service;

import pe.com.Stocknet.entity.Usuario;

public interface UsuarioService {

    Usuario registrar(Usuario usuario);

    Usuario buscarPorUsername(String username);

    Usuario login(String username, String password);
}