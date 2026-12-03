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

    @Override
    public int run(String... args) throws Exception {

        Optional<Pedido> readByNumberNamed = this.pedidoService.buscarPorNumeroNamed("PED-0001");
        if (readByNumberNamed.isPresent()) {
            System.out.println("Pedido encontrado: " + readByNumberNamed.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        Optional<Pedido> readByProductNamed = this.pedidoService.buscarPorProductoNamed("Laptop");
        if (readByProductNamed.isPresent()) {
            System.out.println("Pedido encontrado: " + readByProductNamed.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        Optional<Cliente> clientePorCedula = this.clienteService.buscarPorCedulaNamed("1700000001");
        if (clientePorCedula.isPresent()) {
            System.out.println("Cliente encontrado: " + clientePorCedula.get());
        } else {
            System.out.println("Cliente no encontrado");
        }

        Optional<Cliente> clientePorNombre = this.clienteService.buscarPorNombreNamed("Ana");
        if (clientePorNombre.isPresent()) {
            System.out.println("Cliente encontrado: " + clientePorNombre.get());
        } else {
            System.out.println("Cliente no encontrado");
        }

        Optional<Factura> facturaPorNumero = this.facturaService.buscarPorNumeroNamed("FAC-0001");
        if (facturaPorNumero.isPresent()) {
            System.out.println("Factura encontrada: " + facturaPorNumero.get());
        } else {
            System.out.println("Factura no encontrada");
        }

        Optional<Factura> facturaPorRuc = this.facturaService.buscarPorRucNamed("1790000001001");
        if (facturaPorRuc.isPresent()) {
            System.out.println("Factura encontrada: " + facturaPorRuc.get());
        } else {
            System.out.println("Factura no encontrada");
        }

        Optional<Producto> productoPorNombre = this.productoService.buscarPorNombreNamed("Mouse");
        if (productoPorNombre.isPresent()) {
            System.out.println("Producto encontrado: " + productoPorNombre.get());
        } else {
            System.out.println("Producto no encontrado");
        }

        Optional<Producto> productoPorCategoria = this.productoService.buscarPorCategoriaNamed("Tecnologia");
        if (productoPorCategoria.isPresent()) {
            System.out.println("Producto encontrado: " + productoPorCategoria.get());
        } else {
            System.out.println("Producto no encontrado");
        }

        Optional<Proveedor> proveedorPorRazon = this.proveedorService.buscarPorRazonSocialNamed("Distribuidora UCE");
        if (proveedorPorRazon.isPresent()) {
            System.out.println("Proveedor encontrado: " + proveedorPorRazon.get());
        } else {
            System.out.println("Proveedor no encontrado");
        }

        Optional<Proveedor> proveedorPorCiudad = this.proveedorService.buscarPorCiudadNamed("Quito");
        if (proveedorPorCiudad.isPresent()) {
            System.out.println("Proveedor encontrado: " + proveedorPorCiudad.get());
        } else {
            System.out.println("Proveedor no encontrado");
        }

        return 0;
    }

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }
}