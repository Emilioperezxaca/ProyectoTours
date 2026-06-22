package model.DatosClientes;

import util.RutInvalidoExeption;

/**
 * Clase que representa el rut de clientes
 */

public class Rut {

    private String numero;



    public Rut(String numeroRUT) throws RutInvalidoExeption {
        if (!numeroRUT.matches("[0-9]+-[0-9kK]")) {
            throw new RutInvalidoExeption("Formato de Rut no valido.");
        }
        this.numero = numeroRUT;
    }

    public String getNumero() {
        return numero;
    }

    @Override
    public String toString() {
        return "Rut{" +
                "numero='" + numero + '\'' +
                '}';
    }
}
