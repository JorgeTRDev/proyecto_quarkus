package pe.edu.galaxy.apps.resources;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriBuilder;
import pe.edu.galaxy.apps.dto.MascotaRequest;
import pe.edu.galaxy.apps.dto.MascotaResponse;
import pe.edu.galaxy.apps.services.MascotaService;

import java.util.List;

@Path("/vetpet/v1/mascotas")
@Produces("application/json")
@Consumes("application/json")
public class MascotaResource {

    @Inject
    MascotaService mascotaService;

    @POST
    public Response create(MascotaRequest request) {
        var mascota = mascotaService.create(request);

        var location = UriBuilder.fromPath("/mascotas/{id}")
                .build(mascota.id());

        return Response.created(location).entity(mascota).build();
    }

    @GET
    @Path("/{dni}")
    public List<MascotaResponse> getMascotas(@PathParam("dni") String dni) {
        return mascotaService.getMascotasByCliente(dni);

    }
}
