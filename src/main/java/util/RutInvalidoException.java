package util;

/**
 * Excepción personalizada para informar que un RUT
 * no ha sido ingresado correctamente.
 */
public class RutInvalidoException extends RuntimeException {

    public RutInvalidoException(String message) {
        super(message);
    }
}
