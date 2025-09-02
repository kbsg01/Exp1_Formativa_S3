package command;

import core.DiscountManager;
import service.CarritoService;


/**
 * Comando para aplicar un descuento al carrito de compras.
 */
public class AplicarDescuentoCommand implements ICommand {

    /**
     * Servicio que gestiona el carrito de compras.
     */
    private final CarritoService carritoService;

    /**
     * Gestor de descuentos a aplicar.
     */
    private final DiscountManager discountManager;

    /**
     * Constructor del comando para aplicar un descuento.
     * @param carritoService Servicio del carrito de compras.
     * @param discountManager Gestor de descuentos.
     */
    public AplicarDescuentoCommand(CarritoService carritoService, DiscountManager discountManager) {
        this.carritoService = carritoService;
        this.discountManager = discountManager;
    }

    /**
     * Ejecuta el comando, aplicando el descuento al carrito.
     */
    @Override
    public void ejecutar(){
        carritoService.totalConDescuento(discountManager);
    }
}
