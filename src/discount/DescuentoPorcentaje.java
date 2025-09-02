package discount;

import model.Producto;


/**
 * Decorador de descuento por porcentaje.
 * Aplica un porcentaje de descuento a cualquier producto.
 */
public class DescuentoPorcentaje extends DiscountDecorator {

    /**
     * Porcentaje de descuento a aplicar (ejemplo: 0.15 = 15%).
     */
    private final double percentage;

    /**
     * Constructor del decorador de descuento por porcentaje.
     * @param envuelto Componente de precio a decorar.
     * @param percentage Porcentaje de descuento.
     */
    public DescuentoPorcentaje(PrecioComponent envuelto, double percentage) {
        super(envuelto);
        this.percentage = percentage;
    }

    /**
     * Calcula el precio del producto aplicando el descuento por porcentaje.
     * @param producto Producto a calcular.
     * @return Precio con descuento aplicado.
     */
    @Override
    public double calcular(Producto producto) {
        double precio = super.calcular(producto);
        return precio * (1.0 - percentage);
    }
}

