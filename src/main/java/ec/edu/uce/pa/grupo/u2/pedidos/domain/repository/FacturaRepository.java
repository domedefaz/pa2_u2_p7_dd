package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Factura;

public interface FacturaRepository {

    public void create(Factura factura);

    public Optional<Factura> read(Integer id);

    public Optional<Factura> readByNumeroNamed(String numero);

    public Optional<Factura> readByRucNamed(String ruc);

    public List<Factura> readAll();

    public void update(Factura factura);

    public void delete(Integer id);
}