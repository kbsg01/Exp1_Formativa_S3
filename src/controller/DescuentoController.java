package controller;

import core.DiscountManager;
import view.DescuentosView;


/**
 * Controlador encargado de gestionar la visualización de la cadena de descuentos.
 */
public class DescuentoController {

    /**
     * Gestor de descuentos del sistema.
     */
    private final DiscountManager discountManager;

    /**
     * Vista para mostrar la cadena de descuentos.
     */
    private final DescuentosView descuentosView;

    /**
     * Constructor del controlador de descuentos.
     * @param discountManager Gestor de descuentos.
     * @param descuentosView Vista para mostrar los descuentos.
     */
    public DescuentoController(DiscountManager discountManager, DescuentosView descuentosView) {
        this.discountManager = discountManager;
        this.descuentosView = descuentosView;
    }

    /**
     * Muestra la cadena de descuentos utilizando la vista correspondiente.
     * @param descripcionCadena Descripción de la cadena de descuentos.
     */
    public void mostrarCadena(String descripcionCadena) {
        descuentosView.renderCadena(descripcionCadena);
    }
}
