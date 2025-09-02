package demo;

import command.*;
import controller.*;
import core.DiscountManager;
import discount.*;
import java.util.Optional;
import java.util.Scanner;
import model.*;
import service.*;


/**
 * Aplicación de consola para interactuar con la tienda online.
 * Permite gestionar productos, carrito, descuentos y pedidos desde la terminal.
 */
public class ConsoleApp {

    /** Controlador de productos. */
    private final ProductoController productoController;
    /** Controlador del carrito. */
    private final CarritoController carritoController;
    /** Controlador de descuentos. */
    private final DescuentoController descuentoController;
    /** Controlador de pedidos. */
    private final PedidoController pedidoController;
    /** Servicio del catálogo de productos. */
    private final CatalogoService catalogo;
    /** Servicio del carrito de compras. */
    private final CarritoService carritoService;
    /** Invocador de comandos (patrón Command). */
    private final Invoker invoker = new Invoker();

    /**
     * Constructor de la aplicación de consola.
     * @param producto Controlador de productos.
     * @param carrito Controlador del carrito.
     * @param descuento Controlador de descuentos.
     * @param pedido Controlador de pedidos.
     * @param carritoService Servicio del carrito.
     * @param catalogo Servicio del catálogo.
     */
    public ConsoleApp(ProductoController producto,
                      CarritoController carrito,
                      DescuentoController descuento,
                      PedidoController pedido,
                      CarritoService carritoService,
                      CatalogoService catalogo) {
        this.productoController = producto;
        this.carritoController = carrito;
        this.descuentoController = descuento;
        this.pedidoController = pedido;
        this.carritoService = carritoService;
        this.catalogo = catalogo;
    }

    /**
     * Ejecuta el ciclo principal de la aplicación de consola.
     */
    public void run() {
        Scanner sc = new Scanner(System.in);
        boolean seguir = true;

        while (seguir) {
            showMenu();
            System.out.print("Seleccione opción: ");
            int op = leerEntero(sc, -1);

            switch (op) {
                case 1: // Ver catálogo
                    productoController.mostrarCatalogo();
                    break;
                case 2: // Agregar producto al carrito (Invoker + Command)
                    System.out.print("ID de producto: ");
                    String idAdd = sc.nextLine().trim();
                    System.out.print("Cantidad: ");
                    int cant = leerEntero(sc, 1);
                    Optional<Producto> prodOpt = catalogo.buscarPorId(idAdd);
                    if (prodOpt.isPresent()) {
                        invoker.encolar(new AgregarProductoCommand(carritoService, prodOpt.get(), cant));
                        invoker.ejecutarComandos();
                        carritoController.refrescarVista(DiscountManager.getInstance(), false);
                    } else {
                        System.out.println("Producto no encontrado");
                    }
                    break;
                case 3: // Eliminar producto del carrito (Invoker + Command)
                    System.out.print("ID de producto a eliminar: ");
                    String idDel = sc.nextLine().trim();
                    invoker.encolar(new EliminarProductoCommand(carritoService, idDel));
                    invoker.ejecutarComandos();
                    carritoController.refrescarVista(DiscountManager.getInstance(), false);
                    break;
                case 4: // Ver carrito (base y con descuentos)
                    carritoController.refrescarVista(DiscountManager.getInstance(), false);
                    carritoController.refrescarVista(DiscountManager.getInstance(), true);
                    break;
                case 5: // Configurar descuentos (presets) y aplicar (Invoker)
                    configurarDescuentos(sc);
                    // Evidenciar uso de Command al aplicar los descuentos
                    invoker.encolar(new AplicarDescuentoCommand(carritoService, DiscountManager.getInstance()));
                    invoker.ejecutarComandos();
                    carritoController.refrescarVista(DiscountManager.getInstance(), true);
                    break;
                case 6: // Confirmar pedido
                    System.out.print("Nombre usuario: ");
                    String nombre = sc.nextLine().trim();
                    Usuario u = new Usuario("U-CLI", nombre.isEmpty() ? "Cliente" : nombre);
                    Pedido pedido = pedidoController.confirmarPedido(u, DiscountManager.getInstance());
                    System.out.printf("Pedido %s confirmado para %s por $%.2f%n",
                            pedido.getId(), u.getNombre(), pedido.getTotal());
                    break;
                case 7: // Salir
                    seguir = false;
                    System.out.println("¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        }
        sc.close();
    }

    /**
     * Muestra el menú principal de la aplicación.
     */
    public void showMenu() {
        System.out.println("\n==== Menú Tienda (Consola) ====");
        System.out.println("1. Ver catálogo");
        System.out.println("2. Agregar producto al carrito");
        System.out.println("3. Eliminar producto del carrito");
        System.out.println("4. Ver carrito (base y con descuentos)");
        System.out.println("5. Configurar descuentos (presets)");
        System.out.println("6. Confirmar pedido");
        System.out.println("7. Salir");
    }

    /**
     * Permite configurar los descuentos activos mediante presets.
     * @param sc Scanner para entrada de usuario.
     */
    private void configurarDescuentos(Scanner sc) {
        System.out.println("\nPresets de descuentos:");
        System.out.println("a) -10% general");
        System.out.println("b) -20% en CAMISAS");
        System.out.println("c) -20% CAMISAS y luego -10% general (combinado)");
        System.out.print("Seleccione (a/b/c): ");

        String sel = sc.nextLine().trim().toLowerCase();
        PrecioComponent cadena;

        switch (sel) {
            case "a":
                cadena = new DescuentoPorcentaje(new PrecioBase(), 0.10);
                descuentoController.mostrarCadena("-10% general");
                break;
            case "b":
                cadena = new DescuentoCategoria(new PrecioBase(), Categoria.CAMISAS, 0.20);
                descuentoController.mostrarCadena("-20% en CAMISAS");
                break;
            case "c":
                cadena = new DescuentoPorcentaje(
                        new DescuentoCategoria(new PrecioBase(), Categoria.CAMISAS, 0.20),
                        0.10);
                descuentoController.mostrarCadena("-20% CAMISAS + -10% general");
                break;
            default:
                System.out.println("Selección inválida. Se mantiene la configuración actual.");
                return;
        }
        DiscountManager.getInstance().addDiscount(cadena);
    }

    /**
     * Lee un número entero desde la entrada estándar.
     * @param sc Scanner para entrada de usuario.
     * @param porDefecto Valor por defecto si la entrada no es válida.
     * @return Número entero leído o el valor por defecto.
     */
    private int leerEntero(Scanner sc, int porDefecto) {
        try {
            String s = sc.nextLine().trim();
            return Integer.parseInt(s);
        } catch (Exception e) {
            return porDefecto;
        }
    }
}
