package app;

import data.GestorDatos;
import model.ToursTipo.Tours;
import model.Colaboradores.Guias;
import model.Colaboradores.Operadores;
import model.Colaboradores.Personal;
import model.DatosClientes.Clientes;
import model.DatosClientes.Direccion;
import model.DatosClientes.Rut;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        System.out.println("==== LLANQUIHUE TOUR AGENCIA ====\n");

        // ============================
        // Datos de Clientes
        // ============================
        Direccion direccioncliente1 = new Direccion("Caiquen 957", "San Bernardo", "RM");
        Rut rutValidoCliente1 = new Rut("15933635-2");
        Clientes cliente1 = new Clientes("Emilio Perez", rutValidoCliente1, "985361761", direccioncliente1);

        System.out.println("==== Cliente ====");
        System.out.println(cliente1 + "\n");

        // ============================
        // Datos de Colaboradores
        // ============================
        Operadores operadorDisponible = new Operadores("Cabañas Don Juan", "Alojamiento");
        System.out.println("==== Operador Disponible ====");
        System.out.println(operadorDisponible + "\n");

        Guias guiaDisponible = new Guias("Alberto Gonzalez", "Trekking");
        System.out.println("==== Guía Disponible ====");
        System.out.println(guiaDisponible + "\n");

        Personal personalDisponible = new Personal("Roberto Toledo", 976787766);
        System.out.println("==== Persona a Cargo ====");
        System.out.println(personalDisponible + "\n");

        // Datos de Tours desde TXT

        ArrayList<Tours> listaTxt = GestorDatos.cargarToursTxtCsv();
        if (listaTxt.isEmpty()) {
            System.out.println("No se cargaron tours desde TXT/CSV.\n");
        } else {
            System.out.println("==== Tours cargados desde TXT/CSV ====");
            listaTxt.forEach(System.out::println);

            System.out.println("\n==== Tours con tiempo mayor a 8 horas (TXT/CSV) ====");
            listaTxt.stream()
                    .filter(t -> t.getTiempo() >= 8) // 8 horas
                    .forEach(System.out::println);
        }


        // Datos de Tours desde Excel

        ArrayList<Tours> listaExcel = GestorDatos.cargarToursExcel();
        if (listaExcel.isEmpty()) {
            System.out.println("\nNo se cargaron tours desde Excel.\n");
        } else {
            System.out.println("\n==== Tours cargados desde Excel ====");
            listaExcel.forEach(System.out::println);

            System.out.println("\n==== Tours con tiempo mayor a 8 horas (Excel) ====");
            listaExcel.stream()
                    .filter(t -> t.getTiempo() >= 8) // 8 horas
                    .forEach(System.out::println);
        }

        System.out.println("\n==== Fin de carga de datos ====");
    }
}
