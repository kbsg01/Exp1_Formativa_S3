package core;

import discount.PrecioBase;
import discount.PrecioComponent;
import model.Carrito;
import model.ItemCarrito;
import model.Producto;


/**
 * Gestor central de descuentos. Permite aplicar una cadena de descuentos a productos y carritos.
 * Implementa el patrón Singleton para asegurar una única instancia.
 */
public class DiscountManager {

    /**
     * Instancia única del gestor de descuentos (Singleton).
     */
    private static DiscountManager instance;

    /**
     * Cadena de descuentos a aplicar (patrón Decorator).
     */
    private PrecioComponent cadena;

    /**
     * Constructor privado. Inicializa la cadena con el precio base.
     */
    private DiscountManager() {
        this.cadena = new PrecioBase();
    }

    /**
     * Obtiene la instancia única del gestor de descuentos.
     * @return Instancia de DiscountManager.
     */
    public static DiscountManager getInstance(){
        if (instance == null){
            instance = new DiscountManager();
        }
        return instance;
    }

    /**
     * Agrega una nueva cadena de descuentos.
     * @param precio Cadena de descuentos a aplicar.
     */
    public void addDiscount(PrecioComponent precio){
        if(precio == null){
            throw new IllegalArgumentException("El precio no puede ser nulo");
        }
        this.cadena = precio;
    }

    /**
     * Calcula el precio final de un producto aplicando la cadena de descuentos.
     * @param producto Producto al que se le aplica el descuento.
     * @return Precio final con descuento.
     */
    public double getPrecioFinal(Producto producto){
        return cadena.calcular(producto);
    }

    /**
     * Calcula el total del carrito aplicando la cadena de descuentos a cada producto.
     * @param carrito Carrito de compras.
     * @return Total con descuento aplicado.
     */
    public double getTotalConDescuento(Carrito carrito){
        double total = 0.0;
        for(ItemCarrito item : carrito.getItems()){
            double precioUnidad = getPrecioFinal(item.getProducto());
            total += precioUnidad * item.getCantidad();
        }
        return total;
    }

}
