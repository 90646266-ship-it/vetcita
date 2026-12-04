package pe.edu.continental.vetcita.excepcion;

public class EspecieNoAtendidaException extends CitaException {
    public EspecieNoAtendidaException(String especie) {
        super("Especie no atendida: '" + especie + "'. Solo se atienden PERRO, GATO y AVE.");
    }
}
