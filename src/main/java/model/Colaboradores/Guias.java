package model.Colaboradores;

import model.Persona;
import model.Registrable;

/**
 * Clase que representa a los guías disponibles para atender,
 * mostrando su nombre y el servicio que prestan.
 */
public class Guias extends Persona implements Registrable {

    private String servicio;

    public Guias(String nombre, String apellido, String rut, int edad, String servicio) {
        super(nombre, apellido, rut, edad);
        this.servicio = servicio;
    }

    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    @Override
    public String toString() {
        return "Guía{" +
                "nombre='" + getNombre() + " " + getApellido() + '\'' +
                ", rut='" + getRut() + '\'' +
                ", edad=" + getEdad() +
                ", servicio='" + servicio + '\'' +
                '}';
    }

    // Implementación del método abstracto de Registrable
    @Override
    public String mostrarResumen() {
        return "Guía: " + getNombre() + " " + getApellido() +
                " | Servicio: " + servicio;
    }
}
