package ec.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Producto;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.ProductoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProductoService {

    @Inject
    private ProductoRepository productoRepository;

    public void guardar(Producto producto) {
        this.productoRepository.create(producto);
    }

    public Optional<Producto> buscarPorID(Integer id) {
        return this.productoRepository.read(id);
    }

    public void actualizar(Producto producto) {
        this.productoRepository.update(producto);
    }

    public void eliminar(Integer id) {
        this.productoRepository.delete(id);
    }

    // Named Native
    public Optional<Producto> buscarPorNombreNamedNative(String nombre) {
        return this.productoRepository.readByNombreNamedNative(nombre);
    }

    public Optional<Producto> buscarPorCategoriaNamedNative(String categoria) {
        return this.productoRepository.readByCategoriaNamedNative(categoria);
    }

}