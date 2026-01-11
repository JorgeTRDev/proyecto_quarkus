package pe.edu.galaxy.apps.dto;

public record MascotaResponse(
        String id,
        String nombre,
        String clienteId,
        String especie,
        String edad
) {
}
