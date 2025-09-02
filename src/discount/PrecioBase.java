package discount;


import model.Producto;


/**
 * Componente de precio base sin descuentos.
 * Devuelve el precio original del producto.
 */
public class PrecioBase implements PrecioComponent{

    /**
     * Calcula el precio base del producto (sin descuentos).
     * @param producto Producto a calcular.
     * @return Precio base del producto.
     */
    @Override
    public double calcular(Producto producto) {
        return producto.getPrecioBase();
    }
}
