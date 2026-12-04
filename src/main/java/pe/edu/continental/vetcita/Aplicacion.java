package pe.edu.continental.vetcita;

import pe.edu.continental.vetcita.dominio.SolicitudCita;
import pe.edu.continental.vetcita.servicio.CalculadoraCosto;

import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;

public final class Aplicacion {

    private Aplicacion() {
    }

    public static void main(String[] args) {
        CalculadoraCosto calculadora = new CalculadoraCosto();
        List<SolicitudCita> lote = List.of(
                new SolicitudCita("Firulais", "PERRO", LocalDateTime.of(2026, 12, 5, 9, 0), false, 2),
                new SolicitudCita("Michi", "GATO", LocalDateTime.of(2026, 12, 5, 14, 0), true, 6),
                new SolicitudCita("Piolín", "AVE", LocalDateTime.of(2026, 12, 5, 17, 0), false, 0),
                new SolicitudCita("Bugs", "CONEJO", LocalDateTime.of(2026, 12, 5, 10, 0), false, 1),
                new SolicitudCita("Rex", "PERRO", LocalDateTime.of(2026, 12, 5, 7, 0), true, 3),
                new SolicitudCita("Luna", "GATO", LocalDateTime.of(2026, 12, 6, 11, 0), false, 8) // Domingo
        );

        String resumen = calculadora.procesarLote(lote, Path.of("resumen-citas.txt"));
        System.out.println(resumen);
    }
}