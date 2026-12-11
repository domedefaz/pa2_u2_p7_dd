package ec.edu.uce.pa.grupo.u2;

import java.util.List;

import ec.edu.uce.pa.grupo.u2.pedidos.application.PedidoService;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PedidoService pedidoService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("Hello World");
        /*
         * Optional<Pedido> pedidoNumeroCriteria =
         * this.pedidoService.buscarPorNumeroCriteria("PED-001");
         * if (pedidoNumeroCriteria.isPresent()) {
         * System.out.println("Pedido encontrado por número : " +
         * pedidoNumeroCriteria.get());
         * } else {
         * System.out.println("Pedido no encontrado por número ");
         * }
         */

        List<Pedido> pedidosFiltrados = this.pedidoService.buscarPorFiltros(null, null, null);
        pedidosFiltrados.forEach(p -> System.out.println("Pedido encontrado : " + p));
        List<Pedido> pedidosFiltrados1 = this.pedidoService.buscarPorFiltros(null, "Computadora2", 10.0);
        pedidosFiltrados1.forEach(p -> System.out.println("Pedido encontrado : " + p));

        List<Pedido> pedidosFiltrados2 = this.pedidoService.buscarPorFiltros("PED-001", null, 10.0);
        pedidosFiltrados2.forEach(p -> System.out.println("Pedido encontrado : " + p));

        List<Pedido> pedidosFiltrados3 = this.pedidoService.buscarPorFiltros("PED-001", "Computadora2", null);
        pedidosFiltrados3.forEach(p -> System.out.println("Pedido encontrado : " + p));

        return 0;
    }

}