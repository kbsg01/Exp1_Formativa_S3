package discount;

import model.Producto;


/**
 * Clase abstracta para crear decoradores de descuentos.
 * Permite encadenar descuentos sobre un componente de precio.
 */
public abstract class DiscountDecorator implements PrecioComponent {

    /**
     * Componente de precio envuelto por el decorador.
     */
    protected final PrecioComponent envuelto;

    /**
     * Constructor del decorador de descuentos.
     * @param envuelto Componente de precio a decorar.
     */
    protected DiscountDecorator(PrecioComponent envuelto) {
        this.envuelto = envuelto;
    }

    /**
     * Calcula el precio del producto utilizando el componente envuelto.
     * @param producto Producto a calcular.
     * @return Precio calculado por el componente envuelto.
     */
    @Override
    public double calcular(Producto producto) {
        return envuelto.calcular(producto);
    }
}
