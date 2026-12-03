package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Factura;

public interface FacturaRepository {

    public void create(Factura factura);

    public Optional<Factura> read(Integer id);

    public void update(Factura factura);

    public void delete(Integer id);

    public Optional<Factura> readByNumeroNamedNative(String numero);

    public Optional<Factura> readByRucNamedNative(String ruc);

}