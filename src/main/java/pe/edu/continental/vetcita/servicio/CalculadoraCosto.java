package pe.edu.continental.vetcita.servicio;

import pe.edu.continental.vetcita.dominio.Especie;
import pe.edu.continental.vetcita.dominio.SolicitudCita;
import pe.edu.continental.vetcita.excepcion.CitaException;
import pe.edu.continental.vetcita.excepcion.HorarioNoAtendidoException;

import java.io.BufferedWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class CalculadoraCosto {

    public static final int HORA_APERTURA = 8;
    public static final int HORA_CIERRE = 17;
    public static final BigDecimal PORCENTAJE_RECARGO_URGENCIA = new BigDecimal("0.40");
    public static final int MINIMO_VISITAS_FRECUENTE = 5;
    public static final BigDecimal DESCUENTO_FRECUENTE = new BigDecimal("10.00");
    public static final int MINIMO_VISITAS_VIP = 10;
    public static final BigDecimal DESCUENTO_VIP = new BigDecimal("20.00");
    public static final BigDecimal COSTO_MINIMO_CITA = new BigDecimal("30.00");

    public BigDecimal calcular(Especie especie, LocalDateTime fechaHora, boolean esUrgencia, int visitasPrevias) {
        if (especie == null) {
            throw new IllegalArgumentException("La especie no puede ser nula.");
        }
        validarHorario(fechaHora);

        BigDecimal costo = especie.getTarifaBase();
        costo = aplicarRecargoUrgencia(costo, esUrgencia);
        costo = aplicarDescuentoFrecuente(costo, visitasPrevias);

        return costo.setScale(2, RoundingMode.HALF_UP);
    }

    private void validarHorario(LocalDateTime fechaHora) {
        if (fechaHora == null) {
            throw new HorarioNoAtendidoException("null");
        }
        if (fechaHora.getDayOfWeek() == DayOfWeek.SUNDAY) {
            throw new HorarioNoAtendidoException("Domingo " + fechaHora.toLocalDate());
        }
        int hora = fechaHora.getHour();
        if (hora < HORA_APERTURA || hora > HORA_CIERRE) {
            throw new HorarioNoAtendidoException(hora);
        }
    }

    private BigDecimal aplicarRecargoUrgencia(BigDecimal montoBase, boolean esUrgencia) {
        if (!esUrgencia) {
            return montoBase;
        }
        BigDecimal recargo = montoBase.multiply(PORCENTAJE_RECARGO_URGENCIA);
        return montoBase.add(recargo);
    }

    private BigDecimal aplicarDescuentoFrecuente(BigDecimal montoActual, int visitasPrevias) {
        BigDecimal montoConDescuento = montoActual;
        if (visitasPrevias >= MINIMO_VISITAS_VIP) {
            montoConDescuento = montoActual.subtract(DESCUENTO_VIP);
        } else if (visitasPrevias >= MINIMO_VISITAS_FRECUENTE) {
            montoConDescuento = montoActual.subtract(DESCUENTO_FRECUENTE);
        }
        return montoConDescuento.max(COSTO_MINIMO_CITA);
    }

    public String procesarLote(List<SolicitudCita> solicitudes, Path rutaArchivoSalida) {
        StringBuilder aceptadas = new StringBuilder();
        StringBuilder rechazadas = new StringBuilder();
        BigDecimal totalRecaudado = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        int conteoAceptadas = 0;
        int conteoRechazadas = 0;
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        for (SolicitudCita solicitud : solicitudes) {
            try {
                Especie especie = Especie.desdeTexto(solicitud.especie());
                BigDecimal costo = calcular(especie, solicitud.fechaHora(), solicitud.urgencia(), solicitud.visitasPrevias());
                totalRecaudado = totalRecaudado.add(costo);
                conteoAceptadas++;
                aceptadas.append(String.format("  - Mascota: %-10s | Especie: %-5s | Fecha/Hora: %s | Costo: S/ %.2f%n",
                        solicitud.mascota(), especie.name(), solicitud.fechaHora().format(formato), costo));
            } catch (CitaException e) {
                conteoRechazadas++;
                rechazadas.append(String.format("  - Mascota: %-10s | Motivo: %s%n",
                        solicitud.mascota(), e.getMessage()));
            }
        }

        String resumen = construirReporte(conteoAceptadas, aceptadas.toString(),
                conteoRechazadas, rechazadas.toString(), totalRecaudado);

        guardarResumen(resumen, rutaArchivoSalida);
        return resumen;
    }

    private String construirReporte(int totalAceptadas, String detalleAceptadas,
                                    int totalRechazadas, String detalleRechazadas,
                                    BigDecimal totalRecaudado) {
        return "=== RESUMEN DE PROCESAMIENTO DE CITAS ===\n"
                + "Citas aceptadas (" + totalAceptadas + "):\n"
                + (totalAceptadas == 0 ? "  (Ninguna)\n" : detalleAceptadas)
                + "\nCitas rechazadas (" + totalRechazadas + "):\n"
                + (totalRechazadas == 0 ? "  (Ninguna)\n" : detalleRechazadas)
                + "\nMonto total recaudado: S/ " + totalRecaudado + "\n";
    }

    private void guardarResumen(String contenido, Path rutaArchivo) {
        try (BufferedWriter escritor = Files.newBufferedWriter(rutaArchivo, StandardCharsets.UTF_8)) {
            escritor.write(contenido);
        } catch (IOException e) {
            throw new RuntimeException("No se pudo escribir el archivo de resumen: " + rutaArchivo, e);
        }
    }
}