package pe.edu.continental.vetcita.dominio;

import pe.edu.continental.vetcita.excepcion.EspecieNoAtendidaException;
import java.math.BigDecimal;
import java.util.Locale;

public enum Especie {
    PERRO(new BigDecimal("60.00")),
    GATO(new BigDecimal("50.00")),
    AVE(new BigDecimal("45.00"));

    private final BigDecimal tarifaBase;

    Especie(BigDecimal tarifaBase) {
        this.tarifaBase = tarifaBase;
    }

    public BigDecimal getTarifaBase() {
        return tarifaBase;
    }

    public static Especie desdeTexto(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new EspecieNoAtendidaException(String.valueOf(texto));
        }
        try {
            return Especie.valueOf(texto.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            throw new EspecieNoAtendidaException(texto);
        }
    }
}