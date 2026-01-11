package pe.edu.galaxy.apps.services;

import pe.edu.galaxy.apps.dto.ClienteRequest;
import pe.edu.galaxy.apps.dto.ClienteResponse;

import java.util.Optional;

public interface ClienteService {

    ClienteResponse create(ClienteRequest request);

    Optional<ClienteResponse> getByDni(Integer id);

}
