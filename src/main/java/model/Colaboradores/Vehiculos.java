package model.Colaboradores;

import model.Registrable;

/**
 * Clase que representa los vehículos disponibles para los tours.
 * Contiene información básica como tipo, capacidad y patente.
 */
public class Vehiculos implements Registrable {

    private String tipo;       // Ej: bus, van, automóvil
    private int capacidad;     // Número de pasajeros
    private String patente;    // Identificador único del vehículo

    // Constructor vacío
    public Vehiculos() {
    }

    // Constructor con parámetros
    public Vehiculos(String tipo, int capacidad, String patente) {
        this.tipo = tipo;
        this.capacidad = capacidad;
        this.patente = patente;
    }

    // Getters y Setters
    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    @Override
    public String toString() {
        return "Vehiculo{" +
                "tipo='" + tipo + '\'' +
                ", capacidad=" + capacidad +
                ", patente='" + patente + '\'' +
                '}';
    }

    // Implementación del método abstracto de Registrable
    @Override
    public String mostrarResumen() {
        return "Vehículo: " + tipo + " | Capacidad: " + capacidad +
                " | Patente: " + patente;
    }
}
