package service;

import java.util.ArrayList;
import java.util.UUID;
import model.Carrito;
import model.Pedido;
import model.Usuario;


/**
 * Servicio para gestionar la creación de pedidos.
 */
public class PedidoService {

    /**
     * Crea un nuevo pedido a partir de un usuario, un carrito y un total.
     * @param u Usuario que realiza el pedido.
     * @param c Carrito de compras.
     * @param total Total del pedido.
     * @return Pedido generado.
     */
    public Pedido crearPedido(Usuario u, Carrito c, double total){
        String id = UUID.randomUUID().toString();
        return new Pedido(id, u, new ArrayList<>(c.getItems()), total);
    }
}
