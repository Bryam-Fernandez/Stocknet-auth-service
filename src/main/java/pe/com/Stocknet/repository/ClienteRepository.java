package pe.com.Stocknet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.com.Stocknet.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

    boolean existsByEmail(String email);
}
