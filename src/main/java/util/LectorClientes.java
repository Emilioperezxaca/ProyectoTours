package util;

import model.DatosClientes.Cliente;
import model.DatosClientes.Rut;
import model.DatosClientes.Direccion;

import java.io.*;
import java.util.ArrayList;

public class LectorClientes {

    public static ArrayList<Cliente> cargarClientes(String rutaArchivo) {
        ArrayList<Cliente> clientes = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(";");
                if (datos.length >= 8) {
                    String nombre = datos[0];
                    String apellido = datos[1];
                    Rut rut = new Rut(datos[2]);
                    String telefono = datos[3];
                    String email = datos[4];
                    Direccion dir = new Direccion(datos[5], datos[6], datos[7]);
                    Cliente cliente = new Cliente(nombre + " " + apellido, rut, telefono, email, dir);
                    clientes.add(cliente);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
        }
        return clientes;
    }
}
