package pe.edu.galaxy.apps.repositories;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import pe.edu.galaxy.apps.entities.ClienteEntity;

@ApplicationScoped
public class ClienteRepository implements PanacheRepositoryBase<ClienteEntity, Integer> {
}
