package model.ToursTipo;

public class ServicioTuristico {
    private String nombre;
    private int horas;

    public ServicioTuristico(String nombre, int horas) {
        this.nombre = nombre;
        this.horas = horas;
    }

    public String getNombre() { return nombre; }
    public int getHoras() { return horas; }

    public void mostrarDatosBase() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Duración (horas): " + horas);
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Duración (horas): " + horas;
    }
}

