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
 
    @Override
    public int run(String... args) throws Exception {
 
        Optional<Pedido> readByNumberNamed = this.pedidoService.buscarPorNumeroNative("PED-0001");
        if (readByNumberNamed.isPresent()) {
            System.out.println("Pedido encontrado por SQL NATIVO: "
                    + readByNumberNamed.get());
        } else {
            System.out.println("Pedido no encontrado por SQL NATIVO");
        }
 
        Optional<Pedido> readByProductNamed = this.pedidoService.buscarPorProductoNamed("PED-0001");
        if (readByProductNamed.isPresent()) {
            System.out.println("Pedido encontrado por SQL NATIVO: "
                    + readByProductNamed.get());
        } else {
            System.out.println("Pedido no encontrado por SQL NATIVO");
        }
 
        return 0;
 
    }
 
    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }
 
}