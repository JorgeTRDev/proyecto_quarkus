package pe.edu.galaxy.apps.services;

import pe.edu.galaxy.apps.dto.MascotaRequest;
import pe.edu.galaxy.apps.dto.MascotaResponse;

import java.util.List;

public interface MascotaService {

    MascotaResponse create(MascotaRequest request);

    List<MascotaResponse> getMascotasByCliente(String dni);;

}
