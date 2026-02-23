package pe.com.Stocknet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.com.Stocknet.entity.Usuario;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer>{
   
	Optional<Usuario> findByUsername(String username);
}
