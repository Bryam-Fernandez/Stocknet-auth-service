package pe.com.Stocknet.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import pe.com.Stocknet.model.Producto;

@Service
public class ProductoService {

	private RestTemplate restTemplate = new RestTemplate();

    @Value("${stocknet.api.productos}")
    private String productosApi;

    public List<Producto> listar() {
        Producto[] productos =
                restTemplate.getForObject(productosApi, Producto[].class);
        return Arrays.asList(productos);
    }

    public Producto buscarPorId(Long id) {
        return restTemplate.getForObject(
                productosApi + "/" + id,
                Producto.class
        );
    }
}
