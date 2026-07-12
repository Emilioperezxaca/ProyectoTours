package model.Colaboradores;

import model.Persona;
import model.Registrable;

/**
 * Clase que contiene la información básica del personal
 * disponible para atender.
 */
public class Personal extends Persona implements Registrable {

    private int telefono;

    public Personal(String nombre, String apellido, String rut, int edad, int telefono) {
        super(nombre, apellido, rut, edad);
        this.telefono = telefono;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "Personal{" +
                "nombre='" + getNombre() + " " + getApellido() + '\'' +
                ", rut='" + getRut() + '\'' +
                ", edad=" + getEdad() +
                ", telefono=" + telefono +
                '}';
    }

    // Implementación del método abstracto de Registrable
    @Override
    public String mostrarResumen() {
        return "Personal: " + getNombre() + " " + getApellido() +
                " | Teléfono: " + telefono;
    }
}
