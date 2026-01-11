package pe.edu.galaxy.apps.resources;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriBuilder;
import pe.edu.galaxy.apps.dto.ClienteRequest;
import pe.edu.galaxy.apps.services.ClienteService;

@Path("/vetpet/v1/clientes")
@Produces("application/json")
@Consumes("application/json")
public class ClienteResource {

    @Inject
    ClienteService clienteService;

    @POST
    public Response create(ClienteRequest request) {
        var cliente = clienteService.create(request);

        var location = UriBuilder.fromPath("/clientes/{id}")
                .build(cliente.id());

        return Response.created(location).entity(cliente).build();
    }

    @Path("/{dni}")
    @GET
    public Response getClienteById(@PathParam("dni") Integer dni) {
        var cliente = clienteService.getByDni(dni);

        if (cliente.isEmpty()) {
            return Response.noContent().build();
        }

        return Response.ok(cliente).build();
    }
}
