package pe.com.Stocknet.service;
import pe.com.Stocknet.entity.Cliente;

import java.util.List;

public interface ClienteService {
	 Cliente registrar(Cliente cliente);

	    Cliente buscarPorId(Integer id);

	    List<Cliente> listar();

	    Cliente actualizar(Cliente cliente);

	    void eliminar(Integer id);
}
