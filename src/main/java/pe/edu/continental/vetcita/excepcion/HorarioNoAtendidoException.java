package pe.edu.continental.vetcita.excepcion;

public class HorarioNoAtendidoException extends CitaException {
    public HorarioNoAtendidoException(int hora) {
        super("Horario no atendido: " + hora + ":00. El horario de atención es de 08:00 a 17:00.");
    }

    public HorarioNoAtendidoException(String detalleHorario) {
        super("Horario no atendido: " + detalleHorario + ". Se atiende de lunes a sábado de 08:00 a 17:00.");
    }
}