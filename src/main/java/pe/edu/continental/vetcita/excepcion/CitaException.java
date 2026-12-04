package pe.edu.continental.vetcita.excepcion;

public class CitaException extends RuntimeException {
    public CitaException(String mensaje) {
        super(mensaje);
    }
}