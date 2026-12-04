package edu.ec.uce.pa.grupo.u2.pedidos.application;


import java.util.List;
import java.util.Optional;

import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Venta;
import edu.ec.uce.pa.grupo.u2.pedidos.domain.repository.VentaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped 
@Transactional 
public class VentaService {

     @Inject
    private VentaRepository ventaRepository;

    // CREATE - JPA
    public void guardar(Venta venta) {
        this.ventaRepository.created(venta);
    }

    // READ - JPA
    public Optional<Venta> buscarPorId(Integer id) {
        return this.ventaRepository.read(id);
    }

    // READ - JPQL
    public Optional<Venta> buscarPorNumber(String numeroVenta) {
        return this.ventaRepository.readByNumber(numeroVenta);
    }

    public List<Venta> listarTodo() {
        return this.ventaRepository.readAll();
    }

    // READ - NATIVE QUERY
    public Optional<Venta> buscarPorNumberNative(String numeroVenta) {
        return this.ventaRepository.readByNumberNative(numeroVenta);
    }

    public List<Venta> listarTodoNative() {
        return this.ventaRepository.readAllNative();
    }

    // READ - NAMED QUERY
    public Optional<Venta> buscarPorNumeroNamed(String numeroVenta) {
        return this.ventaRepository.readByNumeroNamed(numeroVenta);
    }

    public Optional<Venta> buscarPorEstadoNamed(String estado) {
        return this.ventaRepository.readByEstadoNamed(estado);
    }

    // READ - NAMED NATIVE QUERY

    public Optional<Venta> buscarPorNumeroNamedNative(String numeroVenta) {
        return this.ventaRepository.readByNumeroNamedNative(numeroVenta);
    }

    public Optional<Venta> buscarPorEstadoNamedNative(String estado) {
        return this.ventaRepository.readByEstadoNamedNative(estado);
    }
    
    // UPDATE - JPA
    public void actualizar(Venta venta) {
        this.ventaRepository.update(venta);
    }

    // DELETE - JPA
    public void eliminar(Integer id) {
        this.ventaRepository.delete(id);
    }
}
