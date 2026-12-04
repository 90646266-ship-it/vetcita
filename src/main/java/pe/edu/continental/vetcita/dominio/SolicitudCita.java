package pe.edu.continental.vetcita.dominio;

import java.time.LocalDateTime;

public record SolicitudCita(String mascota, String especie, LocalDateTime fechaHora, boolean urgencia, int visitasPrevias) {
}