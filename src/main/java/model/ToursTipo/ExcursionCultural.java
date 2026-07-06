package model.ToursTipo;

public class ExcursionCultural extends ServicioTuristico {
    private String lugarHistorico;

    public ExcursionCultural(String nombre, int horas, String lugarHistorico) {
        super(nombre, horas);
        this.lugarHistorico = lugarHistorico;
    }

    @Override
    public void mostrarDatosBase() {
        super.mostrarDatosBase();
        System.out.println("Lugar histórico: " + lugarHistorico);
    }

    @Override
    public String toString() {
        return super.toString() + ", Lugar histórico: " + lugarHistorico;
    }
}
