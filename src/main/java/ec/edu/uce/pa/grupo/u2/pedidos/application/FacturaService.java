package ec.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Factura;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.FacturaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class FacturaService {

    @Inject
    private FacturaRepository facturaRepository;

    public void guardar(Factura factura) {
        this.facturaRepository.create(factura);
    }

    public Optional<Factura> buscarPorID(Integer id) {
        return this.facturaRepository.read(id);
    }

    public void actualizar(Factura factura) {
        this.facturaRepository.update(factura);
    }

    public void eliminar(Integer id) {
        this.facturaRepository.delete(id);
    }

    // Named Native
    public Optional<Factura> buscarPorNumeroNamedNative(String numero) {
        return this.facturaRepository.readByNumeroNamedNative(numero);
    }

    public Optional<Factura> buscarPorRucNamedNative(String ruc) {
        return this.facturaRepository.readByRucNamedNative(ruc);
    }

}