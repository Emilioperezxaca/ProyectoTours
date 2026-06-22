package data;

import model.ToursTipo.Tours;
import org.apache.poi.ss.usermodel.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;

public class GestorDatos {

    // Leer desde TXT o CSV
    public static ArrayList<Tours> cargarToursTxtCsv() {
        ArrayList<Tours> listaTours = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader("C:\\Users\\InBOT\\OneDrive - Fundacion Instituto Profesional Duoc UC\\Escritorio\\IdeaProjects\\LlanquihueTourApp\\src\\main\\resources\\datos.txt"))) {

            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split("[;,]"); // acepta ; o ,
                if (datos.length == 3) {
                    String tipo = datos[0].trim();
                    String ubicacion = datos[1].trim();
                    int tiempo = Integer.parseInt(datos[2].trim());

                    if (!tipo.isBlank() && !ubicacion.isBlank() && tiempo > 0) {
                        listaTours.add(new Tours(tipo, ubicacion, tiempo));
                    } else {
                        System.err.println("Datos inválidos: " + linea);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return listaTours;
    }

    // Leer desde Excel (.xls o .xlsx)
    public static ArrayList<Tours> cargarToursExcel() {
        ArrayList<Tours> listaTours = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(
                "C:\\Users\\InBOT\\OneDrive - Fundacion Instituto Profesional Duoc UC\\Escritorio\\IdeaProjects\\LlanquihueTourApp\\src\\main\\resources\\datos.xlsx");
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheetAt(0); // primera hoja
            boolean primeraFila = true;

            for (Row row : sheet) {
                if (primeraFila) { // saltar encabezado
                    primeraFila = false;
                    continue;
                }
                try {
                    String tipo = row.getCell(0).getStringCellValue();
                    String ubicacion = row.getCell(1).getStringCellValue();
                    int tiempo = (int) row.getCell(2).getNumericCellValue();

                    if (!tipo.isBlank() && !ubicacion.isBlank() && tiempo > 0) {
                        listaTours.add(new Tours(tipo, ubicacion, tiempo));
                    } else {
                        System.err.println("Fila inválida: " + row.getRowNum());
                    }
                } catch (Exception e) {
                    System.err.println("Error en fila " + row.getRowNum() + ": " + e.getMessage());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return listaTours;
    }
}
