package ec.edu.uce.pa.grupo.u2;

import java.util.Optional;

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

        Optional<Pedido> pedidos = this.pedidoService.buscarPorNumeroNamedNative("PDD-001");
        System.out.println("Pedidos encontrados: " + (pedidos.isPresent() ? 1 : 0));

        Optional<Pedido> pedidos2 = this.pedidoService.buscarPorProductoNamedNative("PDD-001");
        System.out.println("Pedidos encontrados: " + (pedidos2.isPresent() ? 1 : 0));

        Optional<Pedido> pedidos3 = this.pedidoService.buscarPorNumeroCriteria("PDD-001");
        System.out.println("Pedidos encontrados: " + (pedidos3.isPresent() ? 1 : 0));

        return 0;
    }

}