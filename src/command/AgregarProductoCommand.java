package command;

import model.Producto;
import service.CarritoService;

public class AgregarProductoICommand implements ICommand {
    private final CarritoService carritoService;
    private final Producto producto;
    private final int cantidad;

    public AgregarProductoICommand(CarritoService carritoService, Producto producto, int cantidad) {
        this.carritoService = carritoService;
        this.producto = producto;
        this.cantidad = cantidad;
    }

    @Override
    public void ejecutar(){
        carritoService.agregar(producto, cantidad);
    }
}
