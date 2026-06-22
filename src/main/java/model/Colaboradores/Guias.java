package model.Colaboradores;

/**
 * Clase que muestra los guias disponibles para atander
 * por nombre y servicio que presta.
 */

public class Guias {

    private String nombre;
    private String servicio;

    public Guias(String nombre, String servicio) {
        this.nombre = nombre;
        this.servicio = servicio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    @Override
    public String toString() {
        return "Guias{" +
                "nombre='" + nombre + '\'' +
                ", servicio='" + servicio + '\'' +
                '}';
    }
}
