package command;

import service.CarritoService;

public class EliminarProductoICommand implements ICommand {
    private final CarritoService carritoService;
    private final String productoId;

    public EliminarProductoICommand(CarritoService carritoService, String productoId) {
        this.carritoService = carritoService;
        this.productoId = productoId;
    }

    @Override
    public void ejecutar(){
        carritoService.eliminar(productoId);
    }

}
