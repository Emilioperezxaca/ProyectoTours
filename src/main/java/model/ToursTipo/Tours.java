package model.ToursTipo;

/*
Clase que represesenta los datos como tipo de tour,
ubicacion del tour y el tiempo estimado de ejecucion
 */

public class Tours {
    private String tipo;
    private String ubicacion;
    private int tiempo;

    public Tours(String tipo, String ubicacion, int tiempo) {
        this.tipo = tipo;
        this.ubicacion = ubicacion;
        this.tiempo = tiempo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public int getTiempo() {
        return tiempo;
    }

    public void setTiempo(int tiempo) {
        this.tiempo = tiempo;
    }

    @Override
    public String toString() {
        return "Tours{" +
                "tipo='" + tipo + '\'' +
                ", ubicacion='" + ubicacion + '\'' +
                ", tiempo=" + tiempo +
                '}';
    }
}
