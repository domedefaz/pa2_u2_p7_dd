package ec.edu.uce.pa.grupo.u2;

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

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("Hello World");

        // Pedido
        Optional<Pedido> pedido = this.pedidoService.buscarPorID(100);
        if (pedido.isPresent()) {
            System.out.println("Pedido encontrado: " + pedido.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        Optional<Pedido> pedidoByNumber = this.pedidoService.buscarPorNumero("PED-0001");
        if (pedidoByNumber.isPresent()) {
            System.out.println("Pedido encontrado por número: " + pedidoByNumber.get());
        } else {
            System.out.println("Pedido no encontrado por número");
        }

        // Cliente
        Optional<Cliente> cliente = this.clienteService.buscarPorID(1);
        if (cliente.isPresent()) {
            System.out.println("Cliente encontrado: " + cliente.get().getNombre());
        } else {
            System.out.println("Cliente no encontrado");
        }

        Optional<Cliente> clienteById = this.clienteService.buscarPorIdentificacion("1723456789");
        if (clienteById.isPresent()) {
            System.out.println("Cliente encontrado por identificación: " + clienteById.get().getNombre());
        } else {
            System.out.println("Cliente no encontrado por identificación");
        }

        // Factura
        Optional<Factura> factura = this.facturaService.buscarPorID(1);
        if (factura.isPresent()) {
            System.out.println("Factura encontrada: " + factura.get().getNumero());
        } else {
            System.out.println("Factura no encontrada");
        }

        Optional<Factura> facturaByNumero = this.facturaService.buscarPorNumero("FAC-0001");
        if (facturaByNumero.isPresent()) {
            System.out.println("Factura encontrada por número: " + facturaByNumero.get().getNumero());
        } else {
            System.out.println("Factura no encontrada por número");
        }

        // Producto
        Optional<Producto> producto = this.productoService.buscarPorID(1);
        if (producto.isPresent()) {
            System.out.println("Producto encontrado: " + producto.get().getNombre());
        } else {
            System.out.println("Producto no encontrado");
        }

        Optional<Producto> productoByCodigo = this.productoService.buscarPorCodigo("PROD-001");
        if (productoByCodigo.isPresent()) {
            System.out.println("Producto encontrado por código: " + productoByCodigo.get().getNombre());
        } else {
            System.out.println("Producto no encontrado por código");
        }

        // Proveedor
        Optional<Proveedor> proveedor = this.proveedorService.buscarPorID(1);
        if (proveedor.isPresent()) {
            System.out.println("Proveedor encontrado: " + proveedor.get().getNombre());
        } else {
            System.out.println("Proveedor no encontrado");
        }

        Optional<Proveedor> proveedorByRuc = this.proveedorService.buscarPorRuc("1790012345001");
        if (proveedorByRuc.isPresent()) {
            System.out.println("Proveedor encontrado por RUC: " + proveedorByRuc.get().getNombre());
        } else {
            System.out.println("Proveedor no encontrado por RUC");
        }

        return 0;
    }

}