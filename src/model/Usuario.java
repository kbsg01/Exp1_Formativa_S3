package model;


/**
 * Representa un usuario del sistema.
 */
public class Usuario {

    /**
     * Identificador único del usuario.
     */
    private final String id;

    /**
     * Nombre del usuario.
     */
    private final String nombre;

    /**
     * Constructor de la clase Usuario.
     * @param id Identificador único.
     * @param nombre Nombre del usuario.
     */
    public Usuario(String id, String nombre) {
        this.id = id;
        this.nombre= nombre;
    }

    /**
     * Obtiene el nombre del usuario.
     */
    public String getNombre() { return nombre; }

    /**
     * Obtiene el identificador del usuario.
     */
    public String getId() { return id; }
}
