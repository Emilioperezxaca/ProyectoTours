package app;

import data.GestorDatos;
import model.Tours;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Usamos GestorDatos para cargar los tours desde datos.txt
        ArrayList<Tours> listaTours = GestorDatos.cargarTours();

        // 1. Muestra todos los elementos
        System.out.println("=== Todos los tours ===");
        for (Tours t : listaTours) {
            System.out.println(t);
        }

        // 2. Filtrar si el tiempo es mayor a 8 horas
        System.out.println("\n=== Tours con tiempo mayor a 8 horas ===");
        for (Tours t : listaTours) {
            if (t.getTiempo() >= 8) {
                System.out.println(t);
            }
        }

            }
        }



