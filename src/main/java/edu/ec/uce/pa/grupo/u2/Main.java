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

        //---------------PEDIDO------------------------
        /*//CREATE(insert)
        Pedido pedido = new Pedido();
        pedido.setProducto("Producto de prueba");
        pedido.setPrecio(100.00);
        pedido.setFecha(LocalDateTime.now());
        pedido.setNumero("PED-0001");
        this.pedidoService.guardar(pedido);

        //UPDATE(actualizar)
        pedido.setPrecio(200.00);
        this.pedidoService.actualizar(pedido);

        Pedido pedido2 = this.pedidoService.buscarPorId(1);
        System.out.println("Pedido actualizado: " + pedido2);

        //DELETE(eliminar)
        this.pedidoService.eliminar(1);
        

        //// ==================== READ - JPQL =====================
         // READ By Number
         System.out.println("\nREAD - JPQL\n");
        Optional<Pedido> pedidoByNumber = this.pedidoService.buscarPorNumero("PED-0001");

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
         System.out.println("\nREAD - NATIVE QUERY\n");
        Optional<Pedido> pedidoNat = this.pedidoService.buscarPorNumeroNative("PED-0001");

        if (pedidoNat.isPresent()) {
            System.out.println("Pedido encontrado: " + pedidoNat.get());
        } else {
            System.out.println("Pedido no encontrado");
        }
        
        // Listar todos
        List<Pedido> listPedidoNat = this.pedidoService.listarTodoNative();
        listPedidoNat.forEach(System.out::println);
        */
        
        Optional<Pedido> pedidoNamed = this.pedidoService.buscarPorNumeroNamedNative("PED-0001");

        if (pedidoNamed.isPresent()) {
            System.out.println("Pedido encontrado: " + pedidoNamed.get());
        } else {
            System.out.println("Pedido no encontrado");
        }
        
        Optional<Pedido> pedidoNamed1 = this.pedidoService.buscarPorProductoNamedNative("Samsung");

        if (pedidoNamed1.isPresent()) {
            System.out.println("Producto encontrado: " + pedidoNamed1.get());
        } else {
            System.out.println("Producto no encontrado");
        }

        return 0;
    }

    

}
