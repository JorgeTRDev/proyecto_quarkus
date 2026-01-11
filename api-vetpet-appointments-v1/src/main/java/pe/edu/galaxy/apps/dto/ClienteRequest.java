package pe.edu.galaxy.apps.dto;

public record ClienteRequest(
        String nombres,
        String apellidos,
        String dni,
        String telefono,
        String email
) {
}
