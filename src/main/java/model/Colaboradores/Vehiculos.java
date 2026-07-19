package model.Colaboradores;

import model.Registrable;

public class Vehiculos implements Registrable {
    private String tipo;
    private int capacidad;
    private String patente;

    public Vehiculos(String tipo, int capacidad, String patente) {
        this.tipo = tipo;
        this.capacidad = capacidad;
        this.patente = patente;
    }

    // Getter para tipo
    public String getTipo() {
        return tipo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public String getPatente() {
        return patente;
    }

    @Override
    public void registrar() {
        System.out.println("Vehículo registrado: " + tipo + " - Patente: " + patente);
    }

    @Override
    public void mostrarDatos() {
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return "Vehículo: " + tipo +
                " - Capacidad: " + capacidad +
                " - Patente: " + patente;
    }
}
