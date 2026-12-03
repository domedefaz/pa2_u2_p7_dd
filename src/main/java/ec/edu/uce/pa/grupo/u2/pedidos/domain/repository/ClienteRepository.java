package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Cliente;

public interface ClienteRepository {

    public void create(Cliente cliente);

    public Optional<Cliente> read(Integer id);

    public void update(Cliente cliente);

    public void delete(Integer id);

    public Optional<Cliente> readByCedulaNamedNative(String cedula);

    public Optional<Cliente> readByCorreoNamedNative(String correo);

}