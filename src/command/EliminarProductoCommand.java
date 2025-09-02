package command;

import service.CarritoService;


/**
 * Comando para eliminar un producto del carrito de compras.
 */
public class EliminarProductoCommand implements ICommand {

    /**
     * Servicio que gestiona el carrito de compras.
     */
    private final CarritoService carritoService;

    /**
     * Identificador del producto a eliminar.
     */
    private final String productoId;

    /**
     * Constructor del comando para eliminar un producto del carrito.
     * @param carritoService Servicio del carrito de compras.
     * @param productoId ID del producto a eliminar.
     */
    public EliminarProductoCommand(CarritoService carritoService, String productoId) {
        this.carritoService = carritoService;
        this.productoId = productoId;
    }

    /**
     * Ejecuta el comando, eliminando el producto del carrito.
     */
    @Override
    public void ejecutar(){
        carritoService.eliminar(productoId);
    }

}
