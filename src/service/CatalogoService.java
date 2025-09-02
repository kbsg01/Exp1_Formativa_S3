package service;

import java.util.*;
import model.Producto;


/**
 * Servicio para gestionar el catálogo de productos.
 */
public class CatalogoService {

    /**
     * Mapa de productos registrados en el catálogo.
     */
    private final Map<String, Producto> productos = new LinkedHashMap<>();

    /**
     * Registra un nuevo producto en el catálogo.
     * @param producto Producto a registrar.
     */
    public void registrar(Producto producto) {
        productos.put(producto.getId(), producto);
    }

    /**
     * Obtiene la colección de productos del catálogo.
     * @return Colección de productos.
     */
    public Collection<Producto> getProductos() {
        return productos.values();
    }

    /**
     * Busca un producto por su id.
     * @param id Id del producto.
     * @return Optional con el producto si existe.
     */
    public Optional<Producto> buscarPorId(String id){
        return Optional.ofNullable(productos.get(id));
    }
}
