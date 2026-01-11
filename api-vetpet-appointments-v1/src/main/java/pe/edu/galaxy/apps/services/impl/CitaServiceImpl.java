package pe.edu.galaxy.apps.services.impl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pe.edu.galaxy.apps.dto.CitaRequest;
import pe.edu.galaxy.apps.dto.CitaResponse;
import pe.edu.galaxy.apps.dto.DetalleCitaRequest;
import pe.edu.galaxy.apps.dto.EstadoCita;
import pe.edu.galaxy.apps.entities.CitaEntity;
import pe.edu.galaxy.apps.entities.DetalleCitaEntity;
import pe.edu.galaxy.apps.entities.MascotaEntity;
import pe.edu.galaxy.apps.mappers.CitaMapper;
import pe.edu.galaxy.apps.repositories.CitaRepository;
import pe.edu.galaxy.apps.repositories.MascotaRepository;
import pe.edu.galaxy.apps.services.CitaService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class CitaServiceImpl implements CitaService {

    @Inject
    CitaRepository citaRepository;

    @Inject
    CitaMapper citaMapper;

    @Inject
    MascotaRepository mascotaRepository;

    @Override
    @Transactional
    public CitaResponse crearCita(CitaRequest request) {

        return Optional.ofNullable(request)
                .map(req -> {
                    MascotaEntity mascota = mascotaRepository
                            .findByIdOptional(Math.toIntExact(req.mascotaId()))
                            .orElseThrow(() -> new IllegalArgumentException("Mascota no encontrada"));

                    if (req.total() == null || req.total().compareTo(BigDecimal.valueOf(20)) < 0) {
                        throw new IllegalArgumentException("El total inicial debe ser 20.00");
                    }

                    CitaEntity cita = new CitaEntity();
                    cita.setMascota(mascota);
                    cita.setFechaCita(req.fechaCita());
                    cita.setEstado(EstadoCita.PROGRAMADA);
                    cita.setTotal(req.total());

                    return cita;
                })
                .map(entity -> {
                    citaRepository.persist(entity);
                    return entity;
                })
                .map(citaMapper::toResponse)
                .orElseThrow(() -> new IllegalArgumentException("Los valores de la cita no pueden ser nulos"));
    }

    @Override
    @Transactional
    public CitaResponse agregarDetalleCita(Long citaId, DetalleCitaRequest request) {

        return citaRepository.findByIdOptional(Math.toIntExact(citaId))
                .map(cita -> {

                    if (cita.getEstado() == EstadoCita.CANCELADA) {
                        throw new IllegalStateException("No se pueden agregar servicios a una cita cancelada");
                    }

                    DetalleCitaEntity detalle = new DetalleCitaEntity();
                    detalle.setServicio(request.servicio());
                    detalle.setPrecio(request.precio());
                    detalle.setCita(cita);

                    cita.getDetalles().add(detalle);

                    BigDecimal nuevoTotal = cita.getDetalles()
                            .stream()
                            .map(DetalleCitaEntity::getPrecio)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);

                    cita.setTotal(nuevoTotal);

                    return cita;
                })
                .map(citaMapper::toResponse)
                .orElseThrow(() -> new IllegalArgumentException("Cita no encontrada"));
    }

    @Override
    public List<CitaResponse> obtenerCitasPorCliente(String dni) {

        return citaRepository.findByClienteDni(dni)
                .stream()
                .map(citaMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public CitaResponse cambiarEstado(Long citaId, EstadoCita nuevoEstado) {

        return citaRepository.findByIdOptional(Math.toIntExact(citaId))
                .map(cita -> {
                    validarCambioEstado(cita.getEstado(), nuevoEstado);
                    cita.setEstado(nuevoEstado);
                    return cita;
                })
                .map(citaMapper::toResponse)
                .orElseThrow(() -> new IllegalArgumentException("Cita no encontrada"));
    }

    private void validarCambioEstado(EstadoCita actual, EstadoCita nuevo) {

        if (actual == EstadoCita.CANCELADA) {
            throw new IllegalStateException("No se puede modificar una cita cancelada");
        }

        if (actual == EstadoCita.ATENDIDA && nuevo != EstadoCita.ATENDIDA) {
            throw new IllegalStateException("Una cita atendida no puede cambiar de estado");
        }
    }

}
