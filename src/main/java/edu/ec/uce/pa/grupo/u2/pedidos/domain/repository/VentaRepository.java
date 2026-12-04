package edu.ec.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Venta;

public interface VentaRepository {

     // CREATE - JPA
    public void created(Venta venta);

    // READ - JPA
    public Optional<Venta> read(Integer id);

    // READ - JPQL
    public Optional<Venta> readByNumber(String numeroVenta);
    public List<Venta> readAll();

    // READ - NATIVE QUERY
    public Optional<Venta> readByNumberNative(String numeroVenta);
    public List<Venta> readAllNative();

    // READ - NAMED QUERY
    public Optional<Venta> readByNumeroNamed(String numeroVenta);
    public Optional<Venta> readByEstadoNamed(String estado);

    // READ - NAMED NATIVE QUERY 
    public Optional<Venta> readByNumeroNamedNative(String numeroVenta);
    public Optional<Venta> readByEstadoNamedNative(String estado);

    // UPDATE - JPA
    public void update(Venta venta);

    // DELETE - JPA
    public void delete(Integer id);
}
