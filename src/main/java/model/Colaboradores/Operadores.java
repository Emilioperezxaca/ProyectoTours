package model.Colaboradores;

import model.Registrable;

public class Operadores implements Registrable {
    private String nombre;
    private String apellido;
    private String rut;
    private int edad;
    private String servicio;

    public Operadores(String nombre, String apellido, String rut, int edad, String servicio) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.rut = rut;
        this.edad = edad;
        this.servicio = servicio;
    }

    // Getter para servicio
    public String getServicio() {
        return servicio;
    }

    @Override
    public void registrar() {
        System.out.println("Operador registrado: " + nombre + " " + apellido);
    }

    @Override
    public void mostrarDatos() {
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return "Operador: " + nombre + " " + apellido +
                " - RUT: " + rut +
                " - Edad: " + edad +
                " - Servicio: " + servicio;
    }
}
