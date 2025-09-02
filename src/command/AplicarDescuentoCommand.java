package command;

import core.DiscountManager;
import service.CarritoService;

public class AplicarDescuentoICommand implements ICommand {
    private final CarritoService carritoService;
    private final DiscountManager discountManager;

    public AplicarDescuentoICommand(CarritoService carritoService, DiscountManager discountManager) {
        this.carritoService = carritoService;
        this.discountManager = discountManager;
    }

    @Override
    public void ejecutar(){
        carritoService.totalConDescuento(discountManager);
    }
}
