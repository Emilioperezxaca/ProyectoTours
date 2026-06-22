package model.Colaboradores;

/**
 * Clase que muestra los operadores disponibles
 * con su nombre y servicio prestado
 */

public class Operadores {

    private String nombre;
    private String servicio;

    public Operadores(String nombre, String servicio) {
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
        return "Operadores{" +
                "nombre='" + nombre + '\'' +
                ", servicio='" + servicio + '\'' +
                '}';
    }
}
