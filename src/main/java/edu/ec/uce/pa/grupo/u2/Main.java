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
        
      /*   //CREATE(insert)
        Pedido pedido = new Pedido();
        pedido.setProducto("Iphone");
        pedido.setPrecio(100.00);
        pedido.setFecha(LocalDateTime.now());
        pedido.setNumero("PED-002");
        this.pedidoService.guardar(pedido);
        
        
        //UPDATE(actualizar)
        pedido.setPrecio(200.00);
        this.pedidoService.actualizar(pedido);

        Optional<Pedido> pedido2 = this.pedidoService.buscarPorId(4);
        System.out.println("Pedido actualizado: " + pedido2);

        //DELETE(eliminar)
        this.pedidoService.eliminar(2);
       
        // ===================== READ - JPA =====================
        // READ (BUSCAR)
        Optional<Pedido> pedido1 = this.pedidoService.buscarPorId(200);
        if (pedido1.isPresent()) {
            System.out.println("Pedido encontrado: " + pedido1.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        // ==================== READ - JPQL =====================
        // READ BY NUMBER
        Optional<Pedido> pedidoByNumber = this.pedidoService.buscarPorNumero("PED-002");
        if (pedidoByNumber.isPresent()) {
            System.out.println("Pedido encontrado por número: " + pedidoByNumber.get());
        } else {
            System.out.println("Pedido no encontrado por número");
        }

        // Listar todos
        List<Pedido> pedidon = this.pedidoService.listarTodo();
        pedidon.forEach(System.out::println);

        // ================ READ - NATIVE QUERY =================
        // Buscar por número
        Optional<Pedido> pedidoNat = this.pedidoService.buscarPorNumeroNative("PED-002");

        if (pedidoNat.isPresent()) {
            System.out.println("Pedido encontrado: " + pedidoNat.get());
        } else {
            System.out.println("Pedido no encontrado");
        }
        
        // Listar todos
        List<Pedido> listPedidoNat = this.pedidoService.listarTodoNative();
        listPedidoNat.forEach(System.out::println);

        // ================ READ - NAMED QUERY =================
        Optional<Pedido> pedidoNamed = this.pedidoService.buscarPorNumeroNamed("PED-002");
        if (pedidoNamed.isPresent()) {
            System.out.println("Pedido encontrado: " + pedidoNamed.get());
        } else {
            System.out.println("Pedido no encontrado");
        }
        
        Optional<Pedido> pedidoNamed1 = this.pedidoService.buscarPorProductoNamed("Iphone");
        if (pedidoNamed1.isPresent()) {
            System.out.println("Producto encontrado: " + pedidoNamed1.get());
        } else {
            System.out.println("Producto no encontrado");
        }

        // ================ READ - NAMED NATIVE QUERY =================
        Optional<Pedido> pedidoNamedNa = this.pedidoService.buscarPorNumeroNamedNative("PED-002");
        if (pedidoNamedNa.isPresent()) {
            System.out.println("Pedido encontrado: " + pedidoNamedNa.get());
        } else {
            System.out.println("Pedido no encontrado");
        }
        
        Optional<Pedido> pedidoNamedNa1 = this.pedidoService.buscarPorProductoNamedNative("Iphone");
        if (pedidoNamedNa1.isPresent()) {
            System.out.println("Producto encontrado: " + pedidoNamedNa1.get());
        } else {
            System.out.println("Producto no encontrado");
        }
        
        // ==================== CRITERIA - PEDIDO ====================
         // READ By Number Criteria
        Optional<Pedido> pedidoCriteria = this.pedidoService.buscarPorNumeroCriteria("PED-002");
        if (pedidoCriteria.isPresent()) {
            System.out.println("Pedido encontrado: " + pedidoCriteria.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        // READ All Filtros Criteria
        List<Pedido> pedidosCriteria = this.pedidoService.buscarTodoCriteria("PED-002", "Samsung", 100.00);
        if (!pedidosCriteria.isEmpty()) {
            System.out.println("Pedidos encontrados:");
            pedidosCriteria.forEach(System.out::println);
        } else {
            System.out.println("No se encontraron pedidos");
        }
*/

        //CREATE(insert)
        Pedido pedido = new Pedido();
        pedido.setProducto("Iphone 16");
        pedido.setPrecio(1300.00);
        pedido.setFecha(LocalDateTime.now());
        pedido.setNumero("PED-003");
        this.pedidoService.guardar(pedido);
        
        Optional<Pedido> pedidoNamed = this.pedidoService.buscarPorNumeroNative("PED-003");

        if (pedidoNamed.isPresent()) {
            System.out.println("Pedido encontrado: " + pedidoNamed.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        Optional<Pedido> pedidoNamed2 = this.pedidoService.buscarPorNumeroNamed("PED-003");

        if (pedidoNamed2.isPresent()) {
            System.out.println("Pedido encontrado: " + pedidoNamed2.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        Optional<Pedido> pedidoNamed4 = this.pedidoService.buscarPorProductoNamed("PED-003");

        if (pedidoNamed4.isPresent()) {
            System.out.println("Pedido encontrado: " + pedidoNamed4.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        return 0;

    }
}