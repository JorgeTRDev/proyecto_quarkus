package pe.edu.galaxy.apps.mappers;

import org.mapstruct.Mapper;
import pe.edu.galaxy.apps.dto.CitaRequest;
import pe.edu.galaxy.apps.dto.CitaResponse;
import pe.edu.galaxy.apps.entities.CitaEntity;

@Mapper(componentModel = "jakarta")
public interface CitaMapper {

    CitaResponse toResponse(CitaEntity entity);

    CitaEntity toEntity(CitaRequest request);

}
