package pe.edu.galaxy.apps.resources;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriBuilder;
import pe.edu.galaxy.apps.dto.*;
import pe.edu.galaxy.apps.services.CitaService;

import java.util.List;

@Path("/vetpet/v1/citas")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class CitaResource {

    @Inject
    CitaService citaService;

    @POST
    public CitaResponse crearCita(CitaRequest request) {
        return citaService.crearCita(request);
    }

    @POST
    @Path("/{citaId}/detalles")
    public CitaResponse agregarDetalle(@PathParam("citaId") Long citaId, DetalleCitaRequest request) {

        return citaService.agregarDetalleCita(citaId, request);
    }

    @PATCH
    @Path("/{citaId}/estado/{estado}")
    public CitaResponse cambiarEstado(@PathParam("citaId") Long citaId, @PathParam("estado") EstadoCita estado) {

        return citaService.cambiarEstado(citaId, estado);
    }

    @GET
    @Path("/cliente/{dni}")
    public List<CitaResponse> listarCitasPorCliente(
            @PathParam("dni") String dni) {

        return citaService.obtenerCitasPorCliente(dni);
    }

}
