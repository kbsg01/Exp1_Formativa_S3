package controller;

import service.CatalogoService;
import view.ProductosView;


/**
 * Controlador encargado de gestionar la visualización del catálogo de productos.
 */
public class ProductoController {

    /**
     * Servicio que gestiona el catálogo de productos.
     */
    private final CatalogoService catalogoService;

    /**
     * Vista para mostrar los productos al usuario.
     */
    private final ProductosView productosView;

    /**
     * Constructor del controlador de productos.
     * @param catalogoService Servicio del catálogo de productos.
     * @param productosView Vista para mostrar los productos.
     */
    public ProductoController(CatalogoService catalogoService, ProductosView productosView) {
        this.catalogoService = catalogoService;
        this.productosView = productosView;
    }

    /**
     * Muestra el catálogo de productos utilizando la vista correspondiente.
     */
    public void mostrarCatalogo() {
        productosView.render(catalogoService.getProductos());
    }
}
