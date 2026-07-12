package model.Proveedores;

import model.Persona;
import model.Registrable;

/**
 * Clase que representa a los proveedores de la empresa,
 * mostrando su información personal y el giro que prestan.
 */
public class Proveedores extends Persona implements Registrable {

    private String giro;

    public Proveedores(String nombre, String apellido, String rut, int edad, String giro) {
        super(nombre, apellido, rut, edad);
        this.giro = giro;
    }

    public String getGiro() {
        return giro;
    }

    public void setGiro(String giro) {
        this.giro = giro;
    }

    @Override
    public String toString() {
        return "Proveedor{" +
                "nombre='" + getNombre() + " " + getApellido() + '\'' +
                ", rut='" + getRut() + '\'' +
                ", edad=" + getEdad() +
                ", giro='" + giro + '\'' +
                '}';
    }

    // Implementación del método abstracto de Registrable
    @Override
    public String mostrarResumen() {
        return "Proveedor: " + getNombre() + " " + getApellido() +
                " | Giro: " + giro;
    }
}
