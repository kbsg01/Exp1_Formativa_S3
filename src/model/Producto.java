package model;

import java.util.Objects;


/**
 * Representa un producto del catálogo.
 */
public class Producto {

    /**
     * Identificador único del producto.
     */
    private final String id;

    /**
     * Nombre del producto.
     */
    private final String nombre;

    /**
     * Categoría a la que pertenece el producto.
     */
    private final Categoria categoria;

    /**
     * Precio base del producto (sin descuentos).
     */
    private final double precioBase;

    /**
     * Constructor de la clase Producto.
     * @param id Identificador único.
     * @param nombre Nombre del producto.
     * @param categoria Categoría del producto.
     * @param precioBase Precio base sin descuentos.
     */
    public Producto(String id, String nombre, Categoria categoria, double precioBase){
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precioBase = precioBase;
    }

    /**
     * Obtiene el identificador del producto.
     */
    public String getId(){ return id; }

    /**
     * Obtiene el nombre del producto.
     */
    public String getNombre(){ return nombre; }

    /**
     * Obtiene la categoría del producto.
     */
    public Categoria getCategoria(){ return categoria; }

    /**
     * Obtiene el precio base del producto.
     */
    public double getPrecioBase(){ return precioBase; }

    /**
     * Compara si dos productos son iguales por su id.
     */
    @Override
    public boolean equals(Object obj){
        return (obj instanceof Producto) && Objects.equals(id, ((Producto)obj).id);
    }

    /**
     * Calcula el hash del producto usando su id.
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
