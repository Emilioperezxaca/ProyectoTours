package util;

/**
 * Clase que genera una exeption en el rut,
 * para informar rut no ingresado correctamente, el cual esta asociado
 * a la clase Rut
 *
 */

public class RutInvalidoExeption extends RuntimeException {

    public RutInvalidoExeption(String message) {

        super(message);
    }
}
