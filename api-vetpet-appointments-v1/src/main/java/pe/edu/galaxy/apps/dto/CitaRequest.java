package pe.edu.galaxy.apps.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CitaRequest(
        Long mascotaId,
        LocalDate fechaCita,
        BigDecimal total
) {
}
