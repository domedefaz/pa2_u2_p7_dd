package ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Auditoria;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.AuditoriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;

@ApplicationScoped 
public class AuditoriaRepositoryImpl implements AuditoriaRepository {

    private EntityManager entityManager;
    
    @Override
    public void create(Auditoria auditoria) {
            this.entityManager.persist(auditoria);
    }

}
