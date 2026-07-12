package data;

import java.util.ArrayList;

import model.Colaboradores.Vehiculos;
import model.Registrable;
import model.Colaboradores.Guias;
import model.Colaboradores.Operadores;
import model.Colaboradores.Personal;
import model.DatosClientes.Clientes;
import model.Proveedores.Proveedores;
import model.DatosClientes.Direccion;

public class GestorEntidades {

    private ArrayList<Registrable> entidades;

    public GestorEntidades() {
        entidades = new ArrayList<>();
    }

    public void cargarEntidades() {
        // Agregamos distintos objetos que implementan Registrable
        entidades.add(new Guias("Pedro", "González", "12.345.678-9", 35, "Ruta Gastronómica"));
        entidades.add(new Operadores("María", "López", "9.876.543-2", 40, "Excursión Cultural"));
        entidades.add(new Personal("Juan", "Pérez", "11.223.344-5", 28, 987654321));
        entidades.add(new Clientes("Ana", "Ramírez", "7.654.321-0", 30, "912345678",
                new Direccion("Av. Los Pinos", "Santiago", "Metropolitana")));
        entidades.add(new Proveedores("Carlos", "Soto", "6.543.210-1", 50, "Transporte"));
        entidades.add(new Vehiculos("Bus", 40, "ABCD-123"));

    }

    public void mostrarEntidades() {
        for (Registrable entidad : entidades) {
            System.out.println(entidad);

            // Lógica diferenciada con instanceof
            if (entidad instanceof Guias) {
                System.out.println("→ Este guía presta el servicio: " + ((Guias) entidad).getServicio());
            } else if (entidad instanceof Operadores) {
                System.out.println("→ Este operador presta el servicio: " + ((Operadores) entidad).getServicio());
            } else if (entidad instanceof Personal) {
                System.out.println("→ Teléfono de contacto: " + ((Personal) entidad).getTelefono());
            } else if (entidad instanceof Clientes) {
                System.out.println("→ Dirección del cliente: " + ((Clientes) entidad).getDireccion());
            } else if (entidad instanceof Proveedores) {
                System.out.println("→ Giro del proveedor: " + ((Proveedores) entidad).getGiro());
            } else if (entidad instanceof Vehiculos) {
                System.out.println("→ Tipo de vehículo: " + ((Vehiculos) entidad).getTipo());
            }
        }
    }
}
