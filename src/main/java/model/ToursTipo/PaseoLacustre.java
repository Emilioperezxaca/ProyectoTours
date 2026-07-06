package model.ToursTipo;

public class PaseoLacustre extends ServicioTuristico {
    private String tipoEmbarcacion;

    public PaseoLacustre(String nombre, int horas, String tipoEmbarcacion) {
        super(nombre, horas);
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    @Override
    public void mostrarDatosBase() {
        super.mostrarDatosBase();
        System.out.println("Tipo de embarcación: " + tipoEmbarcacion);
    }

    @Override
    public String toString() {
        return super.toString() + ", Tipo de embarcación: " + tipoEmbarcacion;
    }
}
