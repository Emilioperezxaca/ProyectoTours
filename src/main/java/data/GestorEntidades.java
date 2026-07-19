package data;

import util.LectorClientes;
import model.Registrable;
import model.DatosClientes.Cliente;
import model.DatosClientes.Rut;
import model.DatosClientes.Direccion;
import model.Colaboradores.Personal;
import model.Proveedores.Proveedores;

import javax.swing.*;
import java.util.ArrayList;

public class GestorEntidades {

    private ArrayList<Registrable> entidadesManuales; // Personal y Proveedores ingresados
    private ArrayList<Cliente> clientesArchivo;       // Clientes cargados desde archivo

    public GestorEntidades() {
        entidadesManuales = new ArrayList<>();
        clientesArchivo = new ArrayList<>();
    }

    // === Cargar clientes desde archivo ===
    public void cargarClientesDesdeArchivo(String rutaArchivo) {
        clientesArchivo = LectorClientes.cargarClientes(rutaArchivo);
    }

    // === Ingreso manual de Personal ===
    public void ingresarPersonalManual() {
        String nombre = JOptionPane.showInputDialog("Ingrese nombre del personal:");
        String rutStr = JOptionPane.showInputDialog("Ingrese RUT del personal (ej: 12.345.678-9):");
        String telefono = JOptionPane.showInputDialog("Ingrese teléfono del personal:");
        String email = JOptionPane.showInputDialog("Ingrese email del personal:");
        String calle = JOptionPane.showInputDialog("Ingrese calle del personal:");
        String ciudad = JOptionPane.showInputDialog("Ingrese ciudad del personal:");
        String region = JOptionPane.showInputDialog("Ingrese región del personal:");
        String cargo = JOptionPane.showInputDialog("Ingrese cargo del personal:");

        try {
            Rut rutObj = new Rut(rutStr);
            Direccion dirObj = new Direccion(calle, ciudad, region);
            Personal personal = new Personal(nombre, rutObj, telefono, email, dirObj, cargo);
            entidadesManuales.add(personal);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al crear Personal: " + e.getMessage());
        }
    }

    // === Ingreso manual de Proveedor ===
    public void ingresarProveedorManual() {
        String nombre = JOptionPane.showInputDialog("Ingrese nombre del proveedor:");
        String rutStr = JOptionPane.showInputDialog("Ingrese RUT del proveedor (ej: 15.933.635-2):");
        String telefono = JOptionPane.showInputDialog("Ingrese teléfono del proveedor:");
        String email = JOptionPane.showInputDialog("Ingrese email del proveedor:");
        String servicio = JOptionPane.showInputDialog("Ingrese servicio que ofrece el proveedor:");
        String calle = JOptionPane.showInputDialog("Ingrese calle del proveedor:");
        String ciudad = JOptionPane.showInputDialog("Ingrese ciudad del proveedor:");
        String region = JOptionPane.showInputDialog("Ingrese región del proveedor:");

        try {
            Rut rutObj = new Rut(rutStr);
            Direccion dirObj = new Direccion(calle, ciudad, region);
            Proveedores proveedor = new Proveedores(nombre, rutObj, telefono, email, dirObj, servicio);
            entidadesManuales.add(proveedor);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al crear Proveedor: " + e.getMessage());
        }
    }

    // === Mostrar resumen de entidades ingresadas manualmente ===
    public void mostrarResumenIngresados() {
        if (entidadesManuales.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No se ingresaron entidades manualmente.");
            return;
        }
        StringBuilder resumen = new StringBuilder("=== Entidades ingresadas manualmente ===\n");
        for (Registrable entidad : entidadesManuales) {
            resumen.append(entidad.toString()).append("\n");
        }
        JOptionPane.showMessageDialog(null, resumen.toString(), "Resumen Manual", JOptionPane.INFORMATION_MESSAGE);
    }

    // === Mostrar resumen de clientes cargados desde archivo ===
    public void mostrarResumenArchivo() {
        if (clientesArchivo.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No se encontraron clientes en el archivo.");
            return;
        }
        StringBuilder resumenArchivo = new StringBuilder("=== Clientes cargados desde archivo ===\n");
        for (Cliente c : clientesArchivo) {
            resumenArchivo.append(c.toString()).append("\n");
        }
        JOptionPane.showMessageDialog(null, resumenArchivo.toString(), "Clientes Archivo", JOptionPane.INFORMATION_MESSAGE);
    }
}
