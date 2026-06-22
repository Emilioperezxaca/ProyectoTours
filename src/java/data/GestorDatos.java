package data;


/*

 */


import model.Tours;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class GestorDatos {
    public static ArrayList<Tours> cargarTours() {
        ArrayList<Tours> listaTours = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("src/main/resources/datos.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(";");
                String tipo = datos[0];
                String ubicacion = datos[1];
                int tiempo = Integer.parseInt(datos[2]);

                Tours tour = new Tours(tipo, ubicacion, tiempo);
                listaTours.add(tour);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return listaTours;
    }
}
