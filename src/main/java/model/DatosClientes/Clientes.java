package model.DatosClientes;

import model.Persona;
import model.Registrable;

/**
 * Clase que presenta los datos de clientes,
 * incluyendo nombre, rut, teléfono y dirección.
 */
public class Clientes extends Persona implements Registrable {

    private String telefono;
    private Direccion direccion;

    public Clientes(String nombre, String apellido, String rut, int edad, String telefono, Direccion direccion) {
        super(nombre, apellido, rut, edad);
        this.telefono = telefono;
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "nombre='" + getNombre() + " " + getApellido() + '\'' +
                ", rut='" + getRut() + '\'' +
                ", edad=" + getEdad() +
                ", telefono='" + telefono + '\'' +
                ", direccion=" + direccion +
                '}';
    }

    // Implementación del método abstracto de Registrable
    @Override
    public String mostrarResumen() {
        return "Cliente: " + getNombre() + " " + getApellido() +
                " | Teléfono: " + telefono +
                " | Ciudad: " + direccion.getCiudad();
    }
}
