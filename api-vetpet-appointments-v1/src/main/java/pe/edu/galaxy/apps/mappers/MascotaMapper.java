package pe.edu.galaxy.apps.mappers;

import org.mapstruct.Mapper;
import pe.edu.galaxy.apps.dto.MascotaRequest;
import pe.edu.galaxy.apps.dto.MascotaResponse;
import pe.edu.galaxy.apps.entities.MascotaEntity;

@Mapper(componentModel = "jakarta")
public interface MascotaMapper {

    MascotaResponse toResponse(MascotaEntity entity);

    MascotaEntity toEntity(MascotaRequest request);
}
