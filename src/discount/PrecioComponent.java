package discount;

import model.Producto;


/**
 * Interfaz para componentes de precio.
 * Permite calcular el precio de un producto, con o sin descuentos.
 */
public interface PrecioComponent {

    /**
     * Calcula el precio del producto.
     * @param producto Producto a calcular.
     * @return Precio calculado.
     */
    double calcular(Producto producto);
}
