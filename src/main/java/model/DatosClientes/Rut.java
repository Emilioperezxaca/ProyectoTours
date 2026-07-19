package model.DatosClientes;

import util.RutInvalidoException;

/**
 * Clase que representa un RUT chileno.
 * Valida el formato y separa el número del dígito verificador.
 */
public class Rut {
    private String numero; // parte numérica sin puntos
    private char dv;       // dígito verificador

    public Rut(String valor) {
        if (!esValido(valor)) {
            throw new RutInvalidoException("RUT inválido: " + valor);
        }
        String[] partes = valor.split("-");
        this.numero = partes[0].replace(".", ""); // elimina puntos
        this.dv = partes[1].charAt(0);
    }

    /** Devuelve la parte numérica del RUT */
    public String getNumero() {
        return numero;
    }

    /** Devuelve el dígito verificador */
    public char getDv() {
        return dv;
    }

    @Override
    public String toString() {
        return numero + "-" + dv;
    }

    /** Validación básica de formato */
    private boolean esValido(String rut) {
        return rut != null && rut.matches("\\d{1,2}\\.\\d{3}\\.\\d{3}-[\\dkK]");
    }
}
