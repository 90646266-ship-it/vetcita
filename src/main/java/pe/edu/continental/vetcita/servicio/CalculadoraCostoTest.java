package pe.edu.continental.vetcita.servicio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pe.edu.continental.vetcita.dominio.Especie;
import pe.edu.continental.vetcita.excepcion.HorarioNoAtendidoException;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraCostoTest {

    private CalculadoraCosto calculadora;
    private final LocalDateTime sabadoValido = LocalDateTime.of(2026, 12, 5, 10, 0);

    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraCosto();
    }

    @Test
    void deberiaCalcularTarifaBasePorEspecie() {
        assertEquals(new BigDecimal("60.00"), calculadora.calcular(Especie.PERRO, sabadoValido, false, 0));
        assertEquals(new BigDecimal("50.00"), calculadora.calcular(Especie.GATO, sabadoValido, false, 0));
        assertEquals(new BigDecimal("45.00"), calculadora.calcular(Especie.AVE, sabadoValido, false, 0));
    }

    @Test
    void deberiaAplicarRecargoPorUrgencia() {
        assertEquals(new BigDecimal("84.00"), calculadora.calcular(Especie.PERRO, sabadoValido, true, 0));
    }

    @Test
    void deberiaAplicarDescuentoSoloDesdeCincoVisitas() {
        assertEquals(new BigDecimal("60.00"), calculadora.calcular(Especie.PERRO, sabadoValido, false, 4));
        assertEquals(new BigDecimal("50.00"), calculadora.calcular(Especie.PERRO, sabadoValido, false, 5));
    }

    @Test
    void deberiaCombinarUrgenciaYDescuento() {
        // Perro (60.00) + 40% urgencia (24.00) = 84.00 - 10.00 descuento = 74.00
        assertEquals(new BigDecimal("74.00"), calculadora.calcular(Especie.PERRO, sabadoValido, true, 5));
    }

    @Test
    void deberiaValidarLimitesDeHorarioYDomingos() {
        LocalDateTime hora07 = LocalDateTime.of(2026, 12, 5, 7, 0);
        LocalDateTime hora08 = LocalDateTime.of(2026, 12, 5, 8, 0);
        LocalDateTime hora17 = LocalDateTime.of(2026, 12, 5, 17, 0);
        LocalDateTime hora18 = LocalDateTime.of(2026, 12, 5, 18, 0);
        LocalDateTime domingo = LocalDateTime.of(2026, 12, 6, 10, 0);

        assertThrows(HorarioNoAtendidoException.class, () -> calculadora.calcular(Especie.PERRO, hora07, false, 0));
        assertDoesNotThrow(() -> calculadora.calcular(Especie.PERRO, hora08, false, 0));
        assertDoesNotThrow(() -> calculadora.calcular(Especie.PERRO, hora17, false, 0));
        assertThrows(HorarioNoAtendidoException.class, () -> calculadora.calcular(Especie.PERRO, hora18, false, 0));
        assertThrows(HorarioNoAtendidoException.class, () -> calculadora.calcular(Especie.PERRO, domingo, false, 0));
    }

    // --- CICLO TDD: Nueva regla (>= 10 visitas -> S/ 20.00 descuento, piso mínimo S/ 30.00) ---
    @Test
    void deberiaAplicarDescuentoMayorDesdeDiezVisitasConPisoMinimo() {
        // Perro: 60.00 - 20.00 = 40.00
        assertEquals(new BigDecimal("40.00"), calculadora.calcular(Especie.PERRO, sabadoValido, false, 10));
        // Ave: 45.00 - 20.00 = 25.00 -> se ajusta al piso mínimo de S/ 30.00
        assertEquals(new BigDecimal("30.00"), calculadora.calcular(Especie.AVE, sabadoValido, false, 10));
    }
}