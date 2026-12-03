package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Cliente;

public interface ClienteRepository {

    public void create(Cliente cliente);

    public Optional<Cliente> read(Integer id);

    public Optional<Cliente> readByCedulaNamed(String cedula);

    public Optional<Cliente> readByNombreNamed(String nombre);

    public List<Cliente> readAll();

    public void update(Cliente cliente);

    public void delete(Integer id);
}