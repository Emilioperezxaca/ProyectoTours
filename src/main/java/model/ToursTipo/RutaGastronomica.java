package model.ToursTipo;

public class RutaGastronomica extends ServicioTuristico {
    private int numeroDeParadas;

    public RutaGastronomica(String nombre, int horas, int numeroDeParadas) {
        super(nombre, horas);
        this.numeroDeParadas = numeroDeParadas;
    }

    @Override
    public void mostrarDatosBase() {
        super.mostrarDatosBase();
        System.out.println("Número de paradas: " + numeroDeParadas);
    }

    @Override
    public String toString() {
        return super.toString() + ", Número de paradas: " + numeroDeParadas;
    }
}

