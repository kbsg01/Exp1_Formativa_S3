package controller;

import core.DiscountManager;
import service.CarritoService;
import view.CarritoView;


/**
 * Controlador encargado de gestionar la visualización del carrito de compras.
 */
public class CarritoController {

    /**
     * Servicio que gestiona el carrito de compras.
     */
    private final CarritoService carritoService;

    /**
     * Vista para mostrar el carrito al usuario.
     */
    private final CarritoView carritoView;

    /**
     * Constructor del controlador de carrito.
     * @param carritoService Servicio del carrito de compras.
     * @param carritoView Vista para mostrar el carrito.
     */
    public CarritoController(CarritoService carritoService, CarritoView carritoView) {
        this.carritoService = carritoService;
        this.carritoView = carritoView;
    }

    /**
     * Refresca la vista del carrito mostrando el total base y, si corresponde, el total con descuento.
     * @param dm Gestor de descuentos a aplicar.
     * @param mostrarDescuento Indica si se debe mostrar el total con descuento.
     */
    public void refrescarVista(DiscountManager dm, boolean mostrarDescuento) {
        double base = carritoService.totalBase();
        double conDesc = mostrarDescuento ? carritoService.totalConDescuento(dm) : -1.0;
        carritoView.render(carritoService.getCarrito(), base, conDesc);
    }
}
