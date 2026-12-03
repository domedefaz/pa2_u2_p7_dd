package ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Factura;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.FacturaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class FacturaRepositoryImpl implements FacturaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Factura factura) {
        this.entityManager.persist(factura);
    }

    @Override
    public Optional<Factura> read(Integer id) {
        Factura factura = this.entityManager.find(Factura.class, id);
        return Optional.ofNullable(factura);
    }

    @Override
    public Optional<Factura> readByNumeroNamed(String numero) {
        TypedQuery<Factura> miQuery = this.entityManager.createNamedQuery("Factura.buscarPorNumero", Factura.class);
        miQuery.setParameter("numero", numero);
        Factura factura = null;
        if (!miQuery.getResultList().isEmpty()) {
            factura = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(factura);
    }

    @Override
    public Optional<Factura> readByRucNamed(String ruc) {
        TypedQuery<Factura> miQuery = this.entityManager.createNamedQuery("Factura.buscarPorRuc", Factura.class);
        miQuery.setParameter("ruc", ruc);
        Factura factura = null;
        if (!miQuery.getResultList().isEmpty()) {
            factura = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(factura);
    }

    @Override
    public List<Factura> readAll() {
        TypedQuery<Factura> query = this.entityManager.createQuery("SELECT f FROM Factura f", Factura.class);
        return query.getResultList();
    }

    @Override
    public void update(Factura factura) {
        this.entityManager.merge(factura);
    }

    @Override
    public void delete(Integer id) {
        Optional<Factura> factura = this.read(id);
        factura.ifPresent(this.entityManager::remove);
    }
}