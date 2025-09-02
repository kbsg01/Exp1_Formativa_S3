package model;

import java.util.*;


/**
 * Representa el carrito de compras de un usuario.
 */
public class Carrito {

    /**
     * Mapa de ítems del carrito, indexados por el id del producto.
     */
    private final Map<String, ItemCarrito> items = new LinkedHashMap<>();

    /**
     * Obtiene la colección de ítems del carrito.
     * @return Colección de ítems.
     */
    public Collection<ItemCarrito> getItems() { return items.values(); }

    /**
     * Agrega un producto al carrito o suma la cantidad si ya existe.
     * @param p Producto a agregar.
     * @param cantidad Cantidad a agregar.
     */
    public void agregarProducto(Producto p, int cantidad){
        ItemCarrito item = items.get(p.getId());
        if(item == null) items.put(p.getId(), new ItemCarrito(p, cantidad));
        else item.setCantidad(item.getCantidad() + cantidad);
    }

    /**
     * Elimina un producto del carrito por su id.
     * @param idProducto Id del producto a eliminar.
     */
    public void eliminarProducto(String idProducto){
        items.remove(idProducto);
    }

    /**
     * Calcula el total base del carrito (sin descuentos).
     * @return Total base del carrito.
     */
    public double totalBase(){
        double total = 0.0;
        for(ItemCarrito it : items.values()){
            total += it.totalBase();
        }
        return total;
    }
}
