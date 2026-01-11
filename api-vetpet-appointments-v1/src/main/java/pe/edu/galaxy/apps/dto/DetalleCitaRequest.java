package pe.edu.galaxy.apps.dto;

import java.math.BigDecimal;

public record DetalleCitaRequest(
        String servicio,
        BigDecimal precio
) {
}
