package pe.edu.galaxy.apps.mappers;

import org.mapstruct.Mapper;
import pe.edu.galaxy.apps.dto.ClienteRequest;
import pe.edu.galaxy.apps.dto.ClienteResponse;
import pe.edu.galaxy.apps.entities.ClienteEntity;

@Mapper(componentModel = "jakarta")
public interface ClienteMapper {

    ClienteResponse toResponse(ClienteEntity entity);

    ClienteEntity toEntity(ClienteRequest request);
}
