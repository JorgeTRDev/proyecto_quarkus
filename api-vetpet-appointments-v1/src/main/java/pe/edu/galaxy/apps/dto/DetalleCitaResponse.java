package pe.edu.galaxy.apps.dto;

import java.math.BigDecimal;

public record DetalleCitaResponse(
        String servicio,
        BigDecimal precio
) {
}
