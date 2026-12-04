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

        // ==================== NAMED QUERY - PEDIDO ====================

        Optional<Pedido> pedidoNamed = this.pedidoService.buscarPorNumeroNamed("PED-0001");
        if (pedidoNamed.isPresent()) {
            System.out.println("Pedido encontrado: " + pedidoNamed.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        Optional<Pedido> pedidoNamed1 = this.pedidoService.buscarPorProductoNamed("Samsung");
        if (pedidoNamed1.isPresent()) {
            System.out.println("Producto encontrado: " + pedidoNamed1.get());
        } else {
            System.out.println("Producto no encontrado");
        }

        // ==================== NAMED QUERY - CLIENTE ====================

        Optional<Cliente> clienteNamed = this.clienteService.buscarPorCedulaNamed("1723456789");
        if (clienteNamed.isPresent()) {
            System.out.println("Cliente encontrado: " + clienteNamed.get());
        } else {
            System.out.println("Cliente no encontrado");
        }

        Optional<Cliente> clienteNamed1 = this.clienteService.buscarPorNombreNamed("Juan");
        if (clienteNamed1.isPresent()) {
            System.out.println("Cliente encontrado: " + clienteNamed1.get());
        } else {
            System.out.println("Cliente no encontrado");
        }

        // ==================== NAMED QUERY - DISTRIBUIDOR ====================

        Optional<Distribuidor> distribuidorNamed = this.distribuidorService.buscarPorRucNamed("1791234567001");
        if (distribuidorNamed.isPresent()) {
            System.out.println("Distribuidor encontrado: " + distribuidorNamed.get());
        } else {
            System.out.println("Distribuidor no encontrado");
        }

        Optional<Distribuidor> distribuidorNamed1 = this.distribuidorService.buscarPorNombreNamed("Distribuidor prueba");
        if (distribuidorNamed1.isPresent()) {
            System.out.println("Distribuidor encontrado: " + distribuidorNamed1.get());
        } else {
            System.out.println("Distribuidor no encontrado");
        }

        // ==================== NAMED QUERY - EMPLEADO ====================

        Optional<Empleado> empleadoNamed = this.empleadoService.buscarPorCedulaNamed("1712345678");
        if (empleadoNamed.isPresent()) {
            System.out.println("Empleado encontrado: " + empleadoNamed.get());
        } else {
            System.out.println("Empleado no encontrado");
        }

        Optional<Empleado> empleadoNamed1 = this.empleadoService.buscarPorNombreNamed("Empleado prueba");
        if (empleadoNamed1.isPresent()) {
            System.out.println("Empleado encontrado: " + empleadoNamed1.get());
        } else {
            System.out.println("Empleado no encontrado");
        }
                
        // ==================== NAMED QUERY - PRODUCTO ====================

        Optional<Producto> productoNamed = this.productoService.buscarPorNombreNamed("Laptop");
        if (productoNamed.isPresent()) {
            System.out.println("Producto encontrado: " + productoNamed.get());
        } else {
            System.out.println("Producto no encontrado");
        }

        Optional<Producto> productoNamed1 = this.productoService.buscarPorPresentacionNamed("Unidad");
        if (productoNamed1.isPresent()) {
            System.out.println("Presentacion encontrada: " + productoNamed1.get());
        } else {
            System.out.println("Presentacion no encontrada");
        }
    
        // ==================== NAMED QUERY - VENTA ====================

        Optional<Venta> ventaNamed = this.ventaService.buscarPorNumeroNamed("VEN-0001");
        if (ventaNamed.isPresent()) {
            System.out.println("Venta encontrada: " + ventaNamed.get());
        } else {
            System.out.println("Venta no encontrada");
        }

        Optional<Venta> ventaNamed1 = this.ventaService.buscarPorEstadoNamed("PENDIENTE");
        if (ventaNamed1.isPresent()) {
            System.out.println("Venta encontrada: " + ventaNamed1.get());
        } else {
            System.out.println("Venta no encontrada");
        }

    return 0;
    }

        

}
