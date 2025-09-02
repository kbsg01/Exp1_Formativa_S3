package model;


/**
 * Representa un ítem dentro del carrito de compras.
 */
public class ItemCarrito {

    /**
     * Producto asociado al ítem.
     */
    private final Producto producto;

    /**
     * Cantidad de unidades del producto.
     */
    private int cantidad;

    /**
     * Constructor de la clase ItemCarrito.
     * @param producto Producto asociado.
     * @param cantidad Cantidad de unidades.
     */
    public ItemCarrito(Producto producto, int cantidad){
        this.producto = producto;
        this.cantidad = cantidad;
    }

    /**
     * Obtiene el producto del ítem.
     */
    public Producto getProducto() { return producto; }

    /**
     * Obtiene la cantidad de unidades.
     */
    public int getCantidad() { return cantidad; }

    /**
     * Establece la cantidad de unidades (no puede ser negativa).
     * @param cantidad Nueva cantidad.
     */
    public void setCantidad(int cantidad ){ this.cantidad = Math.max(0, cantidad); }

    /**
     * Calcula el total base del ítem (precio base * cantidad).
     * @return Total base del ítem.
     */
    public double totalBase(){
        return producto.getPrecioBase() * cantidad;
    }
}
