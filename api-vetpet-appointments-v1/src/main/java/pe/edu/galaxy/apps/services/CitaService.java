package pe.edu.galaxy.apps.services;

import pe.edu.galaxy.apps.dto.CitaRequest;
import pe.edu.galaxy.apps.dto.CitaResponse;
import pe.edu.galaxy.apps.dto.DetalleCitaRequest;
import pe.edu.galaxy.apps.dto.EstadoCita;

import java.util.List;

public interface CitaService {

    CitaResponse crearCita(CitaRequest citaRequest);

    CitaResponse agregarDetalleCita(Long citaId, DetalleCitaRequest detalleCitaRequest);

    CitaResponse cambiarEstado(Long citaId, EstadoCita nuevoEstado);

    List<CitaResponse> obtenerCitasPorCliente(String dni);

}
