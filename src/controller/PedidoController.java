package controller;

import core.DiscountManager;
import model.Pedido;
import model.Usuario;
import service.CarritoService;
import service.PedidoService;


/**
 * Controlador encargado de gestionar la confirmación de pedidos.
 */
public class PedidoController {

    /**
     * Servicio que gestiona el carrito de compras.
     */
    private final CarritoService carritoService;

    /**
     * Servicio que gestiona los pedidos.
     */
    private final PedidoService pedidoService;

    /**
     * Constructor del controlador de pedidos.
     * @param carritoService Servicio del carrito de compras.
     * @param pedidoService Servicio de pedidos.
     */
    public PedidoController(CarritoService carritoService, PedidoService pedidoService) {
        this.carritoService = carritoService;
        this.pedidoService = pedidoService;
    }

    /**
     * Confirma un pedido para el usuario, calculando el total con descuento y creando el pedido.
     * @param usuario Usuario que realiza el pedido.
     * @param dm Gestor de descuentos a aplicar.
     * @return Pedido generado.
     */
    public Pedido confirmarPedido(Usuario usuario, DiscountManager dm) {
        double total = carritoService.totalConDescuento(dm);
        return pedidoService.crearPedido(usuario, carritoService.getCarrito(), total);
    }
}
