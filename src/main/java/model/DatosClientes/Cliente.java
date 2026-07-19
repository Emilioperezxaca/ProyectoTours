package model.DatosClientes;

import model.Persona;
import model.Registrable;
import model.DatosClientes.Direccion;
import model.DatosClientes.Rut;

public class Cliente extends Persona implements Registrable {
    public Cliente(String nombre, Rut rut, String telefono, String email, Direccion direccion) {
        super(nombre, rut, telefono, email, direccion);
    }

    @Override
    public void registrar() {
        System.out.println("Cliente registrado: " + getNombre());
    }

    @Override
    public void mostrarDatos() {
        System.out.println(this.toString());
    }
}
