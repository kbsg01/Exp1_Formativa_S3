package discount;

import model.Producto;

public class PercentageDiscount extends DiscountDecorator {
    private final double percentage;

    public PercentageDiscount(PrecioComponent envuelto, double percentage) {
        super(envuelto);
        this.percentage = percentage;
    }

    @Override
    public double calcular(Producto producto) {
        double precio = super.calcular(producto);
        return precio * (1.0 - percentage);
    }
}

