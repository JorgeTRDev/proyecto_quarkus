package pe.edu.galaxy.apps.services.impl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import pe.edu.galaxy.apps.dto.MascotaRequest;
import pe.edu.galaxy.apps.dto.MascotaResponse;
import pe.edu.galaxy.apps.entities.ClienteEntity;
import pe.edu.galaxy.apps.entities.MascotaEntity;
import pe.edu.galaxy.apps.mappers.MascotaMapper;
import pe.edu.galaxy.apps.repositories.ClienteRepository;
import pe.edu.galaxy.apps.repositories.MascotaRepository;
import pe.edu.galaxy.apps.services.MascotaService;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class MascotaServiceImpl implements MascotaService {

    @Inject
    ClienteRepository clienteRepository;

    @Inject
    MascotaRepository mascotaRepository;

    @Inject
    MascotaMapper mascotaMapper;

    @Override
    @Transactional
    public MascotaResponse create(MascotaRequest request) {
        return Optional.ofNullable(request)
                .map(req -> {
                    ClienteEntity cliente = clienteRepository
                            .find("dni", req.clienteDni())
                            .firstResultOptional()
                            .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado"));

                    MascotaEntity entity = mascotaMapper.toEntity(req);
                    entity.setCliente(cliente);
                    return entity;
                })
                .map(entity -> {
                    mascotaRepository.persist(entity);
                    return entity;
                })
                .map(mascotaMapper::toResponse)
                .orElseThrow(() -> new IllegalArgumentException("La Mascota no debe ser null al crearse."));
    }

    @Override
    public List<MascotaResponse> getMascotasByCliente(String dni) {

        return mascotaRepository
                .find("cliente.dni", dni)
                .list()
                .stream()
                .map(mascotaMapper::toResponse)
                .toList();
    }
}
