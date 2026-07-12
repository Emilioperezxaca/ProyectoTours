package model;

/**
 * Interfaz común para todas las entidades gestionables del sistema.
 * Define el contrato que garantiza que cada clase pueda mostrar un resumen.
 */
public interface Registrable {
    /**
     * Muestra un resumen de la información principal de la entidad.
     */
    String mostrarResumen();
}

