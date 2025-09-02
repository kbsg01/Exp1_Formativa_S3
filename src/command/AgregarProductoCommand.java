package command;

import model.Producto;
import service.CarritoService;


/**
 * Comando para agregar un producto al carrito.
 */
public class AgregarProductoCommand implements ICommand {

    /**
     * Servicio que gestiona el carrito de compras.
     */
    private final CarritoService carritoService;

    /**
     * Producto a agregar al carrito.
     */
    private final Producto producto;

    /**
     * Cantidad del producto a agregar.
     */
    private final int cantidad;

    /**
     * Constructor del comando para agregar un producto al carrito.
     * @param carritoService Servicio del carrito de compras.
     * @param producto Producto a agregar.
     * @param cantidad Cantidad a agregar.
     */
    public AgregarProductoCommand(CarritoService carritoService, Producto producto, int cantidad) {
        this.carritoService = carritoService;
        this.producto = producto;
        this.cantidad = cantidad;
    }

    /**
     * Ejecuta el comando, agregando el producto al carrito.
     */
    @Override
    public void ejecutar(){
        carritoService.agregar(producto, cantidad);
    }
}
