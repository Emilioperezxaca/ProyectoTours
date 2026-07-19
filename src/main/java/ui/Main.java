package ui;

import data.GestorEntidades;

public class Main {
    public static void main(String[] args) {
        GestorEntidades gestor = new GestorEntidades();

        // === Cargar clientes desde archivo ===
        String rutaArchivo = "C:\\Users\\InBOT\\IdeaProjects\\LlanquihueTourApp\\clientes.txt";
        gestor.cargarClientesDesdeArchivo(rutaArchivo);

        // === Ingreso manual de entidades ===
        gestor.ingresarPersonalManual();
        gestor.ingresarProveedorManual();

        // === Mostrar resumen de lo ingresado manualmente ===
        gestor.mostrarResumenIngresados();

        // === Mostrar contenido del archivo clientes.txt ===
        gestor.mostrarResumenArchivo();
    }
}
