package pe.edu.galaxy.apps.repositories;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import pe.edu.galaxy.apps.entities.CitaEntity;

import java.util.List;

@ApplicationScoped
public class CitaRepository implements PanacheRepositoryBase<CitaEntity, Integer> {

    public List<CitaEntity> findByClienteDni(String dni) {
        return find("""
            select distinct c
            from CitaEntity c
            join fetch c.detalles
            join c.mascota m
            join m.cliente cl
            where cl.dni = ?1
        """, dni).list();
    }

}
