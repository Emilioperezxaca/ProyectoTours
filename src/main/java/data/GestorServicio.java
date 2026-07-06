package data;

import model.ToursTipo.ServicioTuristico;
import model.ToursTipo.RutaGastronomica;
import model.ToursTipo.PaseoLacustre;
import model.ToursTipo.ExcursionCultural;

public class GestorServicio {

    public ServicioTuristico[] cargarServicios() {
        // Creamos un arreglo con capacidad para 6 servicios
        ServicioTuristico[] servicios = new ServicioTuristico[6];

        // Dos rutas gastronómicas
        servicios[0] = new RutaGastronomica("Sabores del Lago", 180, 2);
        servicios[1] = new RutaGastronomica("Ruta de la Cerveza Artesanal", 150, 4);

        // Dos paseos lacustres
        servicios[2] = new PaseoLacustre("Travesía Llanquihue", 120, "Catamarán");
        servicios[3] = new PaseoLacustre("Aventura en Kayak", 90, "Kayak individual");

        // Dos excursiones culturales
        servicios[4] = new ExcursionCultural("Historia de Frutillar", 240, "Museo Colonial Alemán");
        servicios[5] = new ExcursionCultural("Patrimonio de Puerto Octay", 200, "Casas patrimoniales");

        return servicios;
    }
}
