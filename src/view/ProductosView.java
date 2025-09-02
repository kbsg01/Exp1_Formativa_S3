package view;

import java.util.Collection;
import model.Producto;



/**
 * Vista para mostrar el catálogo de productos.
 */
public class ProductosView {

    /**
     * Renderiza la lista de productos disponibles en el catálogo.
     * @param productos Colección de productos a mostrar.
     */
    public void render(Collection<Producto> productos) {
        System.out.println("=== Catálogo de productos ===");
        productos.forEach(p -> System.out.printf("[%s] %s (%s) - $%.2f%n",
                p.getId(), p.getNombre(), p.getCategoria(), p.getPrecioBase()));
        System.out.println();
    }
}

