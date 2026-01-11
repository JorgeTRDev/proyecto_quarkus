package pe.edu.galaxy.apps.dto;

public record MascotaRequest(
        String nombre,
        String clienteDni,
        String especie,
        String edad
) {
}
