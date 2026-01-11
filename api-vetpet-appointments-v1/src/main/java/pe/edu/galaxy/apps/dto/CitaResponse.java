package pe.edu.galaxy.apps.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record CitaResponse(
        Long id,
        Long mascotaId,
        LocalDate fechaCita,
        EstadoCita estado,
        BigDecimal total,
        List<DetalleCitaResponse> detalles
) {
}