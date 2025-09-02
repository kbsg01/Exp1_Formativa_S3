package demo;

import controller.*;
import core.DiscountManager;
import discount.*;
import model.*;
import service.*;
import view.CarritoView;
import view.DescuentosView;
import view.ProductosView;


/**
 * Clase de demostración para inicializar y ejecutar la tienda online desde consola.
 * Configura los servicios, controladores, vistas y lanza la aplicación principal.
 */
public class TiendaOnlineDemo {

    /**
     * Método principal. Inicializa la demo y ejecuta la aplicación de consola.
     * @param args Argumentos de línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        // 1. Inicializar servicios base
        CatalogoService catalogoService = new CatalogoService();
        Carrito carrito = new Carrito();
        CarritoService carritoService = new CarritoService(carrito);
        PedidoService pedidoService = new PedidoService();

        // 2. Seed de productos de ejemplo
        catalogoService.registrar(new Producto("P1", "Camisa Oxford", Categoria.CAMISAS, 29990.0));
        catalogoService.registrar(new Producto("P2", "Pantalón Chino", Categoria.PANTALONES, 39990.0));
        catalogoService.registrar(new Producto("P3", "Zapatos Cuero", Categoria.ZAPATOS, 54990.0));
        catalogoService.registrar(new Producto("P4", "Cinturón Cuero", Categoria.ACCESORIOS, 15990.0));

        // 3. Crear vistas y controladores
        ProductosView productosView = new ProductosView();
        CarritoView carritoView = new CarritoView();
        DescuentosView descuentosView = new DescuentosView();

        ProductoController productoController = new ProductoController(catalogoService, productosView);
        CarritoController carritoController = new CarritoController(carritoService, carritoView);
        DescuentoController descuentoController = new DescuentoController(DiscountManager.getInstance(), descuentosView);
        PedidoController pedidoController = new PedidoController(carritoService, pedidoService);

        // 4. Configurar descuentos por defecto
        PrecioComponent cadena = new DescuentoPorcentaje(
                new DescuentoCategoria(new PrecioBase(), Categoria.CAMISAS, 0.20),
                0.10
        );
        DiscountManager.getInstance().addDiscount(cadena);

        // 5. Lanzar ConsoleApp pasando parámetros en el orden del constructor
        ConsoleApp app = new ConsoleApp(
                productoController,
                carritoController,
                descuentoController,
                pedidoController,
                carritoService,
                catalogoService
        );

        app.run();
    }
}