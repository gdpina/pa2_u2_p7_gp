package edu.ec.uce.pa.grupo.u2;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import edu.ec.uce.pa.grupo.u2.pedidos.application.ClienteService;
import edu.ec.uce.pa.grupo.u2.pedidos.application.DistribuidorService;
import edu.ec.uce.pa.grupo.u2.pedidos.application.EmpleadoService;
import edu.ec.uce.pa.grupo.u2.pedidos.application.PedidoService;
import edu.ec.uce.pa.grupo.u2.pedidos.application.ProductoService;
import edu.ec.uce.pa.grupo.u2.pedidos.application.VentaService;
import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Cliente;
import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Distribuidor;
import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Empleado;
import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Producto;
import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Venta;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain 
public class Main implements QuarkusApplication{

    @Inject 
    private PedidoService pedidoService;

    @Inject 
    private ClienteService clienteService;

    @Inject 
    private DistribuidorService distribuidorService;

    @Inject 
    private EmpleadoService empleadoService;

    @Inject 
    private ProductoService productoService;

    @Inject 
    private VentaService ventaService;

    public static void main(String[] arg){
        Quarkus.run(Main.class,arg);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("\nHello, Quarkus\n");

    // =====================================================
    // 1. PEDIDO
    // =====================================================
        //CREATE(insert)
        Pedido pedido = new Pedido();
        pedido.setNumero("PED-001");
        pedido.setFecha(LocalDateTime.now());
        pedido.setPrecio(300.00);
        pedido.setProducto("Samsung");
    
        this.pedidoService.guardar(pedido);
        
         // READ (BUSCAR)
        Optional<Pedido> pedido1 = this.pedidoService.buscarPorId(200);
        if (pedido1.isPresent()) {
            System.out.println("Pedido encontrado: " + pedido1.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        // READ BY NUMBER
        Optional<Pedido> pedidoByNumber = this.pedidoService.bucarPorNumero("PED-001");
        if (pedidoByNumber.isPresent()) {
            System.out.println("Pedido encontrado por número: " + pedidoByNumber.get());
        } else {
            System.out.println("Pedido no encontrado por número");
        }

    // =====================================================
    // 2. CLIENTE
    // =====================================================

    // CREATE (INSERT)
    Cliente cliente = new Cliente();
    cliente.setNombre("Gabriel Ramirez");
    cliente.setCedula("1723456789");
    cliente.setTelefono("0999920011");
    cliente.setDireccion("La Floresta");

    this.clienteService.guardar(cliente);

    // READ (BUSCAR POR ID)
    Optional<Cliente> cliente1 = this.clienteService.buscarPorId(3);
    if (cliente1.isPresent()) {
        System.out.println("Cliente encontrado: " + cliente1.get());
    } else {
        System.out.println("Cliente no encontrado");
    }

    // READ BY CEDULA
    Optional<Cliente> clienteByCedula = this.clienteService.buscarPorCedula("1723456789");
    if (clienteByCedula.isPresent()) {
        System.out.println("Cliente encontrado por cédula: " + clienteByCedula.get());
    } else {
        System.out.println("Cliente no encontrado por cédula");
    }

    // =====================================================
    // 3. DISTRIBUIDOR
    // =====================================================

    // CREATE (INSERT)
    Distribuidor distribuidor = new Distribuidor();
    distribuidor.setNombre("Distribuidora Nacional");
    distribuidor.setRuc("1791234567001");
    distribuidor.setTelefono("022345678");
    distribuidor.setDireccion("Quito");

    this.distribuidorService.guardar(distribuidor);

    // READ (BUSCAR POR ID)
    Optional<Distribuidor> distribuidor1 = this.distribuidorService.buscarPorId(3);
    if (distribuidor1.isPresent()) {
        System.out.println("Distribuidor encontrado: " + distribuidor1.get());
    } else {
        System.out.println("Distribuidor no encontrado");
    }

    // READ BY RUC
    Optional<Distribuidor> distribuidorByRuc = this.distribuidorService.buscarPorRuc("1791234567001");
    if (distribuidorByRuc.isPresent()) {
        System.out.println("Distribuidor encontrado por RUC: " + distribuidorByRuc.get());
    } else {
        System.out.println("Distribuidor no encontrado por RUC");
    }

    // =====================================================
    // 4. EMPLEADO
    // =====================================================

    // CREATE (INSERT)
    Empleado empleado = new Empleado();
    empleado.setNombre("Carlos Perez");
    empleado.setCedula("1712345678");
    empleado.setCargo("Administrador");
    empleado.setSalario(800.00);

    this.empleadoService.guardar(empleado);

    // READ (BUSCAR POR ID)
    Optional<Empleado> empleado1 = this.empleadoService.buscarPorId(3);
    if (empleado1.isPresent()) {
        System.out.println("Empleado encontrado: " + empleado1.get());
    } else {
        System.out.println("Empleado no encontrado");
    }

    // READ BY CEDULA
    Optional<Empleado> empleadoByCedula = this.empleadoService.buscarPorCedula("1712345678");
    if (empleadoByCedula.isPresent()) {
        System.out.println("Empleado encontrado por cédula: " + empleadoByCedula.get());
    } else {
        System.out.println("Empleado no encontrado por cédula");
    }

    // =====================================================
    // 5. PRODUCTO
    // =====================================================

    // CREATE (INSERT)
    Producto producto = new Producto();
    producto.setNombre("Laptop HP");
    producto.setPrecio(750.00);
    producto.setStock(20);
    producto.setPresentacion("Unidad");

    this.productoService.guardar(producto);

    // READ (BUSCAR POR ID)
    Optional<Producto> producto1 = this.productoService.buscarPorId(3);
    if (producto1.isPresent()) {
        System.out.println("Producto encontrado: " + producto1.get());
    } else {
        System.out.println("Producto no encontrado");
    }

    // READ BY NAME
    Optional<Producto> productoByName = this.productoService.buscarPorNombre("Laptop HP");
    if (productoByName.isPresent()) {
        System.out.println("Producto encontrado por nombre: " + productoByName.get());
    } else {
        System.out.println("Producto no encontrado por nombre");
    }

    // =====================================================
    // 6. VENTA
    // =====================================================

    // CREATE (INSERT)
    Venta venta = new Venta();
    venta.setNumeroVenta("VEN-001");
    venta.setFecha(LocalDate.now());
    venta.setTotal(500.00);
    venta.setEstado("PAGADA");

    this.ventaService.guardar(venta);

    // READ (BUSCAR POR ID)
    Optional<Venta> venta1 = this.ventaService.buscarPorId(1);
    if (venta1.isPresent()) {
        System.out.println("Venta encontrada: " + venta1.get());
    } else {
        System.out.println("Venta no encontrada");
    }

    // READ BY NUMBER
    Optional<Venta> ventaByNumber = this.ventaService.buscarPorNumero("VEN-001");
    if (ventaByNumber.isPresent()) {
        System.out.println("Venta encontrada por número: " + ventaByNumber.get());
    } else {
        System.out.println("Venta no encontrada por número");
    }

    

    return 0;
    }

        

}
