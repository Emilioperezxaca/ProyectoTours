package ui;

import javax.swing.JOptionPane;
import java.util.ArrayList;
import model.Registrable;
import model.Colaboradores.Guias;
import model.Colaboradores.Vehiculos;

public class Main {

    public static void main(String[] args) {
        ArrayList<Registrable> entidades = new ArrayList<>();

        // Ingreso de datos para un Guía
        String nombreGuia = JOptionPane.showInputDialog("Ingrese nombre del guía:");
        String apellidoGuia = JOptionPane.showInputDialog("Ingrese apellido del guía:");
        String rutGuia = JOptionPane.showInputDialog("Ingrese RUT del guía:");
        int edadGuia = Integer.parseInt(JOptionPane.showInputDialog("Ingrese edad del guía:"));
        String servicioGuia = JOptionPane.showInputDialog("Ingrese servicio que presta el guía:");

        Guias guia = new Guias(nombreGuia, apellidoGuia, rutGuia, edadGuia, servicioGuia);
        entidades.add(guia);

        // Ingreso de datos para un Vehículo
        String tipoVehiculo = JOptionPane.showInputDialog("Ingrese tipo de vehículo (bus, van, etc.):");
        int capacidadVehiculo = Integer.parseInt(JOptionPane.showInputDialog("Ingrese capacidad del vehículo:"));
        String patenteVehiculo = JOptionPane.showInputDialog("Ingrese patente del vehículo:");

        Vehiculos vehiculo = new Vehiculos(tipoVehiculo, capacidadVehiculo, patenteVehiculo);
        entidades.add(vehiculo);

        // Mostrar resumen de objetos creados
        StringBuilder resumen = new StringBuilder("=== Resumen de Entidades ===\n");
        for (Registrable entidad : entidades) {
            resumen.append(entidad.toString()).append("\n");
        }

        JOptionPane.showMessageDialog(null, resumen.toString(), "Resumen", JOptionPane.INFORMATION_MESSAGE);
    }
}


