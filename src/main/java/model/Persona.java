package model;

import model.DatosClientes.Direccion;
import model.DatosClientes.Rut;

public abstract class Persona {
    private String nombre;
    private Rut rut;
    private String telefono;
    private String email;
    private Direccion direccion;

    public Persona(String nombre, Rut rut, String telefono, String email, Direccion direccion) {
        this.nombre = nombre;
        this.rut = rut;
        this.telefono = telefono;
        this.email = email;
        this.direccion = direccion;
    }

    public String getNombre() { return nombre; }
    public Rut getRut() { return rut; }
    public String getTelefono() { return telefono; }
    public String getEmail() { return email; }
    public Direccion getDireccion() { return direccion; }

    @Override
    public String toString() {
        return nombre + " - RUT: " + rut + " - Dirección: " + direccion;
    }
}
