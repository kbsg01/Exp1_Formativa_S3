package discount;

import model.Categoria;
import model.Producto;


/**
 * Decorador de descuento por categoría de producto.
 * Aplica un porcentaje de descuento solo a los productos de una categoría específica.
 */
public class DescuentoCategoria extends DiscountDecorator {

    /**
     * Categoría a la que se aplica el descuento.
     */
    private final Categoria categoria;

    /**
     * Porcentaje de descuento a aplicar (ejemplo: 0.20 = 20%).
     */
    private double percentage; // 0.20 = 20%

    /**
     * Constructor del decorador de descuento por categoría.
     * @param envuelto Componente de precio a decorar.
     * @param categoria Categoría objetivo del descuento.
     * @param percentage Porcentaje de descuento.
     */
    public DescuentoCategoria(PrecioComponent envuelto, Categoria categoria, double percentage) {
        super(envuelto);
        this.categoria = categoria;
        this.percentage = percentage;
    }

    /**
     * Calcula el precio del producto aplicando el descuento si corresponde a la categoría.
     * @param p Producto a calcular.
     * @return Precio con o sin descuento según la categoría.
     */
    @Override
    public double calcular(Producto p){
        double precio = super.calcular(p);
        if(p.getCategoria().equals(categoria)){
            return precio * (1 - percentage);
        }
        return precio;
    }

}
