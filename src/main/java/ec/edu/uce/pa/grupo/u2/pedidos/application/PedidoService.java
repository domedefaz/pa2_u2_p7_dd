package ec.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PedidoService {

    @Inject
    private PedidoRepository pedidoRepository;

    public void guardar(Pedido pedido) {
        this.pedidoRepository.create(pedido);
    }

    public Optional<Pedido> buscarPorID(Integer id) {
        return this.pedidoRepository.read(id);
    }

    public Optional<Pedido> buscarPorNumero(String numero) {
        return this.pedidoRepository.readByNumber(numero);
    }

    public void actualizar(Pedido pedido) {
        this.pedidoRepository.update(pedido);
    }

    public void eliminar(Integer id) {
        this.pedidoRepository.delete(id);
    }

    public List<Pedido> buscarPorTodo() {
        return this.pedidoRepository.readAll();
    }

    // native
    public Optional<Pedido> buscarPorNumeroNative(String numero) {
        return this.pedidoRepository.readByNumberNative(numero);
    }

    public List<Pedido> buscarPorTodoNative() {
        return this.pedidoRepository.readAllNative();
    }

    // metodo para buscar por numero Named
    public Optional<Pedido> buscarPorNumeroNamed(String numero) {
        return this.pedidoRepository.readByNumberNamed(numero);
    }

    // metodo para buscar por producto Named
    public Optional<Pedido> buscarPorProductoNamed(String producto) {
        return this.pedidoRepository.readByProductNamed(producto);
    }

    // metodo para buscar por numero Named Native
    public Optional<Pedido> buscarPorNumeroNamedNative(String numero) {
        return this.pedidoRepository.readByNumberNamedNative(numero);
    }

    // metodo para buscar por producto Named Native
    public Optional<Pedido> buscarPorProductoNamedNative(String producto) {
        return this.pedidoRepository.readByProductNamedNative(producto);
    }

    // metodo para buscar por numero Criteria
    public Optional<Pedido> buscarPorNumeroCriteria(String numero) {
        return this.pedidoRepository.readByNumberCriteria(numero);
    }

    // metodo con varios filtros
    public List<Pedido> buscarPorFiltros(String numero, String producto, Double precioMinimo) {
        return this.pedidoRepository.readAllFiltros(numero, producto, precioMinimo);
    }
}