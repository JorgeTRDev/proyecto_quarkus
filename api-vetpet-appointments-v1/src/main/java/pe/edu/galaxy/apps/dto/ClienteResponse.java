package pe.edu.galaxy.apps.dto;

public record ClienteResponse(
        String id,
        String nombres,
        String apellidos,
        String dni,
        String telefono,
        String email
) {
}
