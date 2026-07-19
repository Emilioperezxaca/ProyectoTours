package data;

import model.DatosClientes.Cliente;
import java.util.ArrayList;
import java.util.HashMap;

public class GestorClientes {
    private ArrayList<Cliente> listaClientes;
    private HashMap<String, Cliente> mapaClientes; // clave: RUT

    public GestorClientes() {
        listaClientes = new ArrayList<>();
        mapaClientes = new HashMap<>();
    }

    // Agregar cliente
    public void agregarCliente(Cliente cliente) {
        listaClientes.add(cliente);
        mapaClientes.put(cliente.getRut().getNumero(), cliente);
    }

    // Mostrar todos los clientes
    public void mostrarClientes() {
        for (Cliente c : listaClientes) {
            System.out.println(c);
        }
    }

    // Buscar cliente por RUT
    public Cliente buscarPorRut(String rut) {
        return mapaClientes.get(rut);
    }

    // Filtrar clientes por ciudad
    public ArrayList<Cliente> filtrarPorCiudad(String ciudad) {
        ArrayList<Cliente> resultado = new ArrayList<>();
        for (Cliente c : listaClientes) {
            if (c.getDireccion().getCiudad().equalsIgnoreCase(ciudad)) {
                resultado.add(c);
            }
        }
        return resultado;
    }
}
