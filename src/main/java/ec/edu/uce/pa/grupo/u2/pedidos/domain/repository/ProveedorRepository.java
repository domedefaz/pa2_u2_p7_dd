package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Proveedor;

public interface ProveedorRepository {

    // Create
    public void create(Proveedor proveedor);

    // Read por id
    public Optional<Proveedor> read(Integer id);

    public Optional<Proveedor> readByRazonSocialNative(String razonSocial);

    public List<Proveedor> readAllNative();

    // Update
    public void update(Proveedor proveedor);

    // Delete
    public void delete(Integer id);

}