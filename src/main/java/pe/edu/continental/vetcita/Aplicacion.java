package pe.edu.continental.vetcita;

import jakarta.persistence.EntityManagerFactory;
import pe.edu.continental.vetcita.dominio.Cita;
import pe.edu.continental.vetcita.dominio.Especie;
import pe.edu.continental.vetcita.dominio.Mascota;
import pe.edu.continental.vetcita.persistencia.CitaRepositorio;
import pe.edu.continental.vetcita.persistencia.ConfiguracionBd;
import pe.edu.continental.vetcita.persistencia.FabricaPersistencia;
import pe.edu.continental.vetcita.servicio.CalculadoraCosto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public final class Aplicacion {

    private Aplicacion() {
    }

    public static void main(String[] args) {
        CalculadoraCosto calculadora = new CalculadoraCosto();
        ConfiguracionBd configBd = ConfiguracionBd.desdeEntorno();

        try (EntityManagerFactory emf = FabricaPersistencia.crear(configBd)) {
            CitaRepositorio repositorio = new CitaRepositorio(emf);

            Mascota firulais = new Mascota("Firulais", "PERRO", 2);
            Mascota michi = new Mascota("Michi", "GATO", 6);
            repositorio.guardarMascota(firulais);
            repositorio.guardarMascota(michi);

            LocalDate fechaCitas = LocalDate.of(2026, 12, 5);
            LocalDateTime h1 = fechaCitas.atTime(9, 0);
            LocalDateTime h2 = fechaCitas.atTime(11, 0);
            LocalDateTime h3 = fechaCitas.atTime(15, 0);

            BigDecimal c1 = calculadora.calcular(Especie.PERRO, h1, false, firulais.getVisitasPrevias());
            BigDecimal c2 = calculadora.calcular(Especie.GATO, h2, true, michi.getVisitasPrevias());
            BigDecimal c3 = calculadora.calcular(Especie.PERRO, h3, true, firulais.getVisitasPrevias());

            repositorio.guardar(new Cita(h1, false, c1, firulais));
            repositorio.guardar(new Cita(h2, true, c2, michi));
            repositorio.guardar(new Cita(h3, true, c3, firulais));

            System.out.println("=== LISTADO DE CITAS DEL DÍA (" + fechaCitas + ") ===");
            List<Cita> citas = repositorio.citasDelDia(fechaCitas);
            for (Cita c : citas) {
                System.out.printf("Hora: %s | Mascota: %-10s | Especie: %-5s | Costo: S/ %.2f%n",
                        c.getFechaHora().toLocalTime(),
                        c.getMascota().getNombre(),
                        c.getMascota().getEspecie(),
                        c.getCosto());
            }
        }
    }
}