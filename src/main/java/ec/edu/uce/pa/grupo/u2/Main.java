package ec.edu.uce.pa.grupo.u2;

import java.time.LocalDateTime;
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
    private ProductoService productoService;

    @Inject
    private ProveedorService proveedorService;

    @Inject
    private FacturaService facturaService;

    @Override
    public int run(String... args) throws Exception {

        // Pedido
        Pedido pedidoUno = new Pedido();
        pedidoUno.setProducto("laptop");
        pedidoUno.setPrecio(100.0);
        pedidoUno.setFecha(LocalDateTime.now());
        pedidoUno.setNumero("PED-0001");
        this.pedidoService.guardar(pedidoUno);

        Optional<Pedido> pedidoNumeroNamedNative = this.pedidoService.buscarPorNumeroNamedNative("PED-0001");
        if (pedidoNumeroNamedNative.isPresent()) {
            System.out.println("Pedido encontrado por número: " + pedidoNumeroNamedNative.get());
        } else {
            System.out.println("Pedido no encontrado por número");
        }

        Optional<Pedido> pedidoProductoNamedNative = this.pedidoService.buscarPorProductoNamedNative("laptop");
        if (pedidoProductoNamedNative.isPresent()) {
            System.out.println("Pedido encontrado por producto: " + pedidoProductoNamedNative.get());
        } else {
            System.out.println("Pedido no encontrado por producto");
        }

        // Cliente
        Cliente clienteUno = new Cliente();
        clienteUno.setCedula("1712345678");
        clienteUno.setNombre("Ana");
        clienteUno.setApellido("Lopez");
        clienteUno.setCorreo("ana@correo.com");
        this.clienteService.guardar(clienteUno);

        Optional<Cliente> clienteCedulaNamedNative = this.clienteService.buscarPorCedulaNamedNative("1712345678");
        if (clienteCedulaNamedNative.isPresent()) {
            System.out.println("Cliente encontrado por cedula: " + clienteCedulaNamedNative.get());
        } else {
            System.out.println("Cliente no encontrado por cedula");
        }

        Optional<Cliente> clienteCorreoNamedNative = this.clienteService.buscarPorCorreoNamedNative("ana@correo.com");
        if (clienteCorreoNamedNative.isPresent()) {
            System.out.println("Cliente encontrado por correo: " + clienteCorreoNamedNative.get());
        } else {
            System.out.println("Cliente no encontrado por correo");
        }

        // Producto
        Producto productoUno = new Producto();
        productoUno.setNombre("Mouse");
        productoUno.setPrecioUnitario(25.0);
        productoUno.setStock(15);
        productoUno.setCategoria("Perifericos");
        this.productoService.guardar(productoUno);

        Optional<Producto> productoNombreNamedNative = this.productoService.buscarPorNombreNamedNative("Mouse");
        if (productoNombreNamedNative.isPresent()) {
            System.out.println("Producto encontrado por nombre: " + productoNombreNamedNative.get());
        } else {
            System.out.println("Producto no encontrado por nombre");
        }

        Optional<Producto> productoCategoriaNamedNative = this.productoService
                .buscarPorCategoriaNamedNative("Perifericos");
        if (productoCategoriaNamedNative.isPresent()) {
            System.out.println("Producto encontrado por categoria: " + productoCategoriaNamedNative.get());
        } else {
            System.out.println("Producto no encontrado por categoria");
        }

        // Proveedor
        Proveedor proveedorUno = new Proveedor();
        proveedorUno.setRazonSocial("TechCorp");
        proveedorUno.setTelefono("0999999999");
        proveedorUno.setDireccion("Av. Amazonas");
        proveedorUno.setCiudad("Quito");
        this.proveedorService.guardar(proveedorUno);

        Optional<Proveedor> proveedorRazonNamedNative = this.proveedorService
                .buscarPorRazonSocialNamedNative("TechCorp");
        if (proveedorRazonNamedNative.isPresent()) {
            System.out.println("Proveedor encontrado por razon social: " + proveedorRazonNamedNative.get());
        } else {
            System.out.println("Proveedor no encontrado por razon social");
        }

        Optional<Proveedor> proveedorCiudadNamedNative = this.proveedorService.buscarPorCiudadNamedNative("Quito");
        if (proveedorCiudadNamedNative.isPresent()) {
            System.out.println("Proveedor encontrado por ciudad: " + proveedorCiudadNamedNative.get());
        } else {
            System.out.println("Proveedor no encontrado por ciudad");
        }

        // Factura
        Factura facturaUno = new Factura();
        facturaUno.setNumero("FAC-0001");
        facturaUno.setRuc("1790012345001");
        facturaUno.setSubtotal(100.0);
        facturaUno.setTotal(115.0);
        this.facturaService.guardar(facturaUno);

        Optional<Factura> facturaNumeroNamedNative = this.facturaService.buscarPorNumeroNamedNative("FAC-0001");
        if (facturaNumeroNamedNative.isPresent()) {
            System.out.println("Factura encontrada por numero: " + facturaNumeroNamedNative.get());
        } else {
            System.out.println("Factura no encontrada por numero");
        }

        Optional<Factura> facturaRucNamedNative = this.facturaService.buscarPorRucNamedNative("1790012345001");
        if (facturaRucNamedNative.isPresent()) {
            System.out.println("Factura encontrada por ruc: " + facturaRucNamedNative.get());
        } else {
            System.out.println("Factura no encontrada por ruc");
        }

        return 0;

    }

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

}