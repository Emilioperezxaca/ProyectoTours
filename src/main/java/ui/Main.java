package ui;

import data.GestorServicio;
import model.ToursTipo.ServicioTuristico;

public class Main {
    public static void main(String[] args) {
        // Instanciamos el gestor
        GestorServicio gestor = new GestorServicio();

        // Cargamos los servicios turísticos
        ServicioTuristico[] servicios = gestor.cargarServicios();

        // Mostramos cada servicio con su toString()
        System.out.println("=== Lista de Servicios Turísticos ===");
        for (ServicioTuristico servicio : servicios) {
            System.out.println(servicio);
        }
    }
}


