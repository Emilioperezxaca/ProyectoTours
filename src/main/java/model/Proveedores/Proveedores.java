package model.Proveedores;

import model.Persona;
import model.Registrable;
import model.DatosClientes.Direccion;
import model.DatosClientes.Rut;

public class Proveedores extends Persona implements Registrable {
    private String tipoServicio;

    public Proveedores(String nombre, Rut rut, String telefono, String email, Direccion direccion, String tipoServicio) {
        super(nombre, rut, telefono, email, direccion);
        this.tipoServicio = tipoServicio;
    }

    // Getter para tipoServicio
    public String getTipoServicio() {
        return tipoServicio;
    }

    @Override
    public void registrar() {
        System.out.println("Proveedor registrado: " + getNombre() + " - Servicio: " + tipoServicio);
    }

    @Override
    public void mostrarDatos() {
        System.out.println(this.toString() + " - Servicio: " + tipoServicio);
    }

    @Override
    public String toString() {
        return super.toString() + " - Servicio: " + tipoServicio;
    }
}
