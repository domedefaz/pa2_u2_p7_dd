package ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Producto;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.ProductoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;

@ApplicationScoped
public class ProductoRepositoryImpl implements ProductoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Producto producto) {
        this.entityManager.persist(producto);
    }

    @Override
    public Optional<Producto> read(Integer id) {
        Producto producto = this.entityManager.find(Producto.class, id);
        return Optional.ofNullable(producto);
    }

    @Override
    public void update(Producto producto) {
        this.entityManager.merge(producto);
    }

    @Override
    public void delete(Integer id) {
        Optional<Producto> producto = this.read(id);
        producto.ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<Producto> readByNombreNative(String nombre) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM productos p WHERE p.prod_nombre = :nombre",
                Producto.class);

        myQuery.setParameter("nombre", nombre);

        return Optional.ofNullable((Producto) myQuery.getSingleResult());
    }

    @Override
    public List<Producto> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM productos",
                Producto.class);

        return myQuery.getResultList();
    }
}