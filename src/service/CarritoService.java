package service;

import core.DiscountManager;
import model.Carrito;
import model.Producto;


/**
 * Servicio para gestionar las operaciones sobre el carrito de compras.
 */
public class CarritoService {

    /**
     * Carrito de compras asociado al servicio.
     */
    private final Carrito carrito;

    /**
     * Constructor del servicio de carrito.
     * @param carrito Carrito de compras a gestionar.
     */
    public CarritoService(Carrito carrito) {
        this.carrito = carrito;
    }

    /**
     * Agrega un producto al carrito.
     * @param p Producto a agregar.
     * @param cantidad Cantidad a agregar.
     */
    public void agregar(Producto p, int cantidad) {
        carrito.agregarProducto(p, cantidad);
    }

    /**
     * Elimina un producto del carrito por su id.
     * @param productoId Id del producto a eliminar.
     */
    public void eliminar(String productoId) {
        carrito.eliminarProducto(productoId);
    }

    /**
     * Obtiene el carrito gestionado por el servicio.
     * @return Carrito de compras.
     */
    public Carrito getCarrito(){
        return carrito;
    }

    /**
     * Calcula el total base del carrito (sin descuentos).
     * @return Total base del carrito.
     */
    public double totalBase() {
        return carrito.totalBase();
    }

    /**
     * Calcula el total del carrito aplicando los descuentos.
     * @param dm Gestor de descuentos.
     * @return Total con descuento aplicado.
     */
    public double totalConDescuento(DiscountManager dm){
        return dm.getTotalConDescuento(carrito);
    }
}
