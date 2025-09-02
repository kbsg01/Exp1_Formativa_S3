package view;


/**
 * Vista para mostrar la cadena de descuentos activos.
 */
public class DescuentosView {

    /**
     * Renderiza la descripción de la cadena de descuentos.
     * @param descripcion Descripción de los descuentos activos.
     */
    public void renderCadena(String descripcion) {
        System.out.println("=== Descuentos activos ===");
        System.out.println(descripcion);
        System.out.println();
    }
}
