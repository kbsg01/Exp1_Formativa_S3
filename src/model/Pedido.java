package model;

import java.time.LocalDateTime;
import java.util.*;


/**
 * Representa un pedido realizado por un usuario.
 */
public class Pedido {

    /**
     * Identificador único del pedido.
     */
    private final String id;

    /**
     * Usuario que realizó el pedido.
     */
    private final Usuario usuario;

    /**
     * Lista de ítems del carrito incluidos en el pedido.
     */
    private final List<ItemCarrito> items;

    /**
     * Fecha y hora en que se realizó el pedido.
     */
    private LocalDateTime fecha;

    /**
     * Total del pedido.
     */
    private final double total;

    /**
     * Constructor de la clase Pedido.
     * @param id Identificador único.
     * @param usuario Usuario que realiza el pedido.
     * @param items Lista de ítems del carrito.
     * @param total Total del pedido.
     */
    public Pedido(String id, Usuario usuario, List<ItemCarrito> items, double total) {
        this.id = id;
        this.usuario = usuario;
        this.items = items;
        this.fecha = fecha;
        this.total = total;
    }

    /**
     * Obtiene el identificador del pedido.
     */
    public String getId() { return id; }

    /**
     * Obtiene el usuario que realizó el pedido.
     */
    public Usuario getUsuario() { return usuario; }

    /**
     * Obtiene la lista de ítems del pedido.
     */
    public List<ItemCarrito> getItems() { return Collections.unmodifiableList(items); }

    /**
     * Obtiene la fecha del pedido.
     */
    public LocalDateTime getFecha() { return fecha; }

    /**
     * Obtiene el total del pedido.
     */
    public double getTotal() { return total; }
}
