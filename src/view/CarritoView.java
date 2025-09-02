package view;

import model.Carrito;
import model.ItemCarrito;


/**
 * Vista para mostrar el contenido del carrito de compras.
 */
public class CarritoView {

    /**
     * Renderiza el carrito mostrando los productos, el total base y el total con descuentos.
     * @param c Carrito a mostrar.
     * @param totalBase Total sin descuentos.
     * @param totalConDescuento Total con descuentos (si corresponde).
     */
    public void render(Carrito c, double totalBase, double totalConDescuento) {
        System.out.println("=== Carrito ===");
        for (ItemCarrito it : c.getItems()) {
            System.out.printf("%dx %s $%.2f c/u\n", it.getCantidad(), it.getProducto().getNombre(), it.getProducto().getPrecioBase());
        }
        System.out.printf("Total base: $%.2f\n", totalBase);
        if (totalConDescuento >= 0) {
            System.out.printf("Total con descuentos: $%.2f\n", totalConDescuento);
        }
        System.out.println();
    }

}
