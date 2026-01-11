package pe.edu.galaxy.apps.services.impl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pe.edu.galaxy.apps.dto.ClienteRequest;
import pe.edu.galaxy.apps.dto.ClienteResponse;
import pe.edu.galaxy.apps.mappers.ClienteMapper;
import pe.edu.galaxy.apps.repositories.ClienteRepository;
import pe.edu.galaxy.apps.services.ClienteService;

import java.util.Optional;

@ApplicationScoped
public class ClienteServiceImpl implements ClienteService {

    @Inject
    ClienteRepository clienteRepository;

    @Inject
    ClienteMapper clienteMapper;

    @Override
    @Transactional
    public ClienteResponse create(ClienteRequest request) {
        return Optional.ofNullable(request)
                .map(clienteMapper::toEntity)
                .map(entity -> {
                    clienteRepository.persist(entity);
                    return entity;
                })
                .map(clienteMapper::toResponse)
                .orElseThrow(() -> new IllegalArgumentException("El Cliente no debe null al crearse."));
    }

    @Override
    public Optional<ClienteResponse> getByDni(Integer dni) {
        return clienteRepository
                .find("dni", dni)
                .firstResultOptional()
                .map(clienteMapper::toResponse);
    }

}
