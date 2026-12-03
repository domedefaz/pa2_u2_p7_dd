package ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Factura;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.FacturaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;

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
    public void update(Factura factura) {
        this.entityManager.merge(factura);
    }

    @Override
    public void delete(Integer id) {
        Optional<Factura> factura = this.read(id);
        factura.ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<Factura> readByNumeroNative(String numero) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM facturas f WHERE f.fact_numero = :numero",
                Factura.class);

        myQuery.setParameter("numero", numero);

        return Optional.ofNullable((Factura) myQuery.getSingleResult());
    }

    @Override
    public List<Factura> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM facturas",
                Factura.class);

        return myQuery.getResultList();
    }
}