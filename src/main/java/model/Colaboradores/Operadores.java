package model.Colaboradores;

import model.Persona;
import model.Registrable;

/**
 * Clase que representa a los operadores de la empresa,
 * mostrando su información personal y el servicio que prestan.
 */
public class Operadores extends Persona implements Registrable {

    private String servicio;

    public Operadores(String nombre, String apellido, String rut, int edad, String servicio) {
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
        return "Operador{" +
                "nombre='" + getNombre() + " " + getApellido() + '\'' +
                ", rut='" + getRut() + '\'' +
                ", edad=" + getEdad() +
                ", servicio='" + servicio + '\'' +
                '}';
    }

    // Implementación del método abstracto de Registrable
    @Override
    public String mostrarResumen() {
        return "Operador: " + getNombre() + " " + getApellido() +
                " | Servicio: " + servicio;
    }
}
