package model.Colaboradores;

import model.Persona;
import model.Registrable;
import model.DatosClientes.Direccion;
import model.DatosClientes.Rut;

public class Personal extends Persona implements Registrable {
    private String cargo;

    public Personal(String nombre, Rut rut, String telefono, String email, Direccion direccion, String cargo) {
        super(nombre, rut, telefono, email, direccion);
        this.cargo = cargo;
    }

    @Override
    public void registrar() {
        System.out.println("Personal registrado: " + getNombre() + " - Cargo: " + cargo);
    }

    @Override
    public void mostrarDatos() {
        System.out.println(this.toString() + " - Cargo: " + cargo);
    }
}
