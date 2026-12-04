package pe.edu.continental.vetcita;

import pe.edu.continental.vetcita.dominio.SolicitudCita;
import pe.edu.continental.vetcita.servicio.CalculadoraCosto;

import java.nio.file.Path;
import java.util.List;

public final class Aplicacion {

    private Aplicacion() {
    }

    public static void main(String[] args) {
        CalculadoraCosto calculadora = new CalculadoraCosto();
        List<SolicitudCita> lote = List.of(
                new SolicitudCita("Firulais", "PERRO", 9, false, 2),
                new SolicitudCita("Michi", "GATO", 14, true, 6),
                new SolicitudCita("Piolín", "AVE", 17, false, 0),
                new SolicitudCita("Bugs", "CONEJO", 10, false, 1),     // EspecieNoAtendidaException
                new SolicitudCita("Rex", "PERRO", 7, true, 3),         // HorarioNoAtendidoException (< 8)
                new SolicitudCita("Luna", "GATO", 19, false, 8)        // HorarioNoAtendidoException (> 17)
        );

        String resumen = calculadora.procesarLote(lote, Path.of("resumen-citas.txt"));
        System.out.println(resumen);
    }
}