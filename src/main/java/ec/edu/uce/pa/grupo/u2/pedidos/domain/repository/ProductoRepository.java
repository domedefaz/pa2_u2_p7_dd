package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Producto;

public interface ProductoRepository {

    public void create(Producto producto);

    public Optional<Producto> read(Integer id);

    public void update(Producto producto);

    public void delete(Integer id);

    public Optional<Producto> readByNombreNamedNative(String nombre);

    public Optional<Producto> readByCategoriaNamedNative(String categoria);

}