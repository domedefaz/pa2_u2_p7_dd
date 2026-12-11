package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;

public interface PedidoRepository {

    // Create
    public void create(Pedido pedido);

    // Read por id
    public Optional<Pedido> read(Integer id);

    // Buscar por num
    public Optional<Pedido> readByNumber(String numero);

    // namedQuery por numero
    public Optional<Pedido> readByNumberNamed(String numero);

    // namedQuery por Producto
    public Optional<Pedido> readByProductNamed(String producto);
    // namedQuery por numero

    public Optional<Pedido> readByNumberNamedNative(String numero);

    // namedQuery por Producto
    public Optional<Pedido> readByProductNamedNative(String producto);

    // Criteria por numero
    public Optional<Pedido> readByNumberCriteria(String numero);

    // Leer todo
    public List<Pedido> readAll();

    public List<Pedido> readAllFiltros(String numero, String producto, Double precioMinimo);

    public Optional<Pedido> readByNumberNative(String numero);

    // Leer todo()
    public List<Pedido> readAllNative();

    // Update
    public void update(Pedido pedido);

    // Delete
    public void delete(Integer id);

}