package model.Proveedores;

/**
 * Clase que muestra nuestros proveedores
 * y el giro que no presta
 */

public class Proveedores {

    private String nombre;
    private String giro;

    public Proveedores(String nombre, String giro) {
        this.nombre = nombre;
        this.giro = giro;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getGiro() {
        return giro;
    }

    public void setGiro(String giro) {
        this.giro = giro;
    }

    @Override
    public String toString() {
        return "Proveedores{" +
                "nombre='" + nombre + '\'' +
                ", giro='" + giro + '\'' +
                '}';
    }
}
