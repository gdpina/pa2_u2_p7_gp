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

    //=======CLIENTE================
    // ================ READ - NATIVE QUERY =================
    // Buscar por cédula
    Optional<Cliente> clienteNat = this.clienteService.buscarPorCedulaNative("1723456789");
    if (clienteNat.isPresent()) {
        System.out.println("Cliente encontrado: " + clienteNat.get());
    } else {
        System.out.println("Cliente no encontrado");
    }

    // Listar todos
    List<Cliente> listClienteNat = this.clienteService.listarTodoNative();
    listClienteNat.forEach(System.out::println);

    //=======DISTRIBUIDOR================
    // ================ READ - NATIVE QUERY =================
    // Buscar por RUC
    Optional<Distribuidor> distribuidorNat = this.distribuidorService.buscarPorRucNative("1791234567001");
    if (distribuidorNat.isPresent()) {
        System.out.println("Distribuidor encontrado: " + distribuidorNat.get());
    } else {
        System.out.println("Distribuidor no encontrado");
    }

    // Listar todos
    List<Distribuidor> listDistribuidorNat = this.distribuidorService.listarTodoNative();
    listDistribuidorNat.forEach(System.out::println);

     //=======EMPLEADO================
    // ================ READ - NATIVE QUERY =================
    // Buscar por cédula
    Optional<Empleado> empleadoNat = this.empleadoService.buscarPorCedulaNative("1712345678");
    if (empleadoNat.isPresent()) {
        System.out.println("Empleado encontrado: " + empleadoNat.get());
    } else {
        System.out.println("Empleado no encontrado");
    }

    // Listar todos
    List<Empleado> listEmpleadoNat = this.empleadoService.listarTodoNative();
    listEmpleadoNat.forEach(System.out::println);
    
    //=======PEDIDO================
    // ================ READ - NATIVE QUERY =================
    // Buscar por número
    Optional<Pedido> pedidoNat = this.pedidoService.buscarPorNumeroNative("PED-0001");
    if (pedidoNat.isPresent()) {
        System.out.println("Pedido encontrado: " + pedidoNat.get());
    } else {
        System.out.println("Pedido no encontrado");
    }

    // Listar todos
    List<Pedido> listPedidoNat = this.pedidoService.listarTodoNative();
    listPedidoNat.forEach(System.out::println);

    //=======PRODUCTO================
    // ================ READ - NATIVE QUERY =================
    // Buscar por nombre
    Optional<Producto> productoNat = this.productoService.buscarPorNameNative("Laptop");
    if (productoNat.isPresent()) {
        System.out.println("Producto encontrado: " + productoNat.get());
    } else {
        System.out.println("Producto no encontrado");
    }

    // Listar todos
    List<Producto> listProductoNat = this.productoService.listarTodoNative();
    listProductoNat.forEach(System.out::println);

    //=======VENTA================
    // ================ READ - NATIVE QUERY =================
    // Buscar por número
    Optional<Venta> ventaNat = this.ventaService.buscarPorNumberNative("VEN-0001");
    if (ventaNat.isPresent()) {
        System.out.println("Venta encontrada: " + ventaNat.get());
    } else {
        System.out.println("Venta no encontrada");
    }

    // Listar todos
    List<Venta> listVentaNat = this.ventaService.listarTodoNative();
    listVentaNat.forEach(System.out::println);
    
    return 0;
    }

        

}
