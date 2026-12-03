package ec.edu.uce.pa.grupo.u2;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.application.ClienteService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.FacturaService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.PedidoService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.ProductoService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.ProveedorService;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Cliente;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Factura;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Producto;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Proveedor;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PedidoService pedidoService;

    @Inject
    private ClienteService clienteService;

    @Inject
    private FacturaService facturaService;

    @Inject
    private ProductoService productoService;

    @Inject
    private ProveedorService proveedorService;

    @Override
    public int run(String... args) throws Exception {

        // read by number native
        Optional<Pedido> pedidoByNumberNative = this.pedidoService.buscarPorNumeroNative("PED-022");
        if (pedidoByNumberNative.isPresent()) {
            System.out.println("Pedido encontrado por SQL NATIVO: " + pedidoByNumberNative.get());
        } else {
            System.out.println("Pedido no encontrado por SQL NATIVO");
        }

        // read all Native
        List<Pedido> pedidoCompletoNative = this.pedidoService.readAllNative();
        for (Pedido pedido3 : pedidoCompletoNative) {
            System.out.println(pedido3);
        }

        // cliente native
        List<Cliente> clientesNative = this.clienteService.readAllNative();
        for (Cliente c : clientesNative) {
            System.out.println(c);
        }

        // factura native
        List<Factura> facturasNative = this.facturaService.readAllNative();
        for (Factura f : facturasNative) {
            System.out.println(f);
        }

        // producto native
        List<Producto> productosNative = this.productoService.readAllNative();
        for (Producto p : productosNative) {
            System.out.println(p);
        }

        // proveedor native
        List<Proveedor> proveedoresNative = this.proveedorService.readAllNative();
        for (Proveedor pv : proveedoresNative) {
            System.out.println(pv);
        }

        return 0;

    }

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

}