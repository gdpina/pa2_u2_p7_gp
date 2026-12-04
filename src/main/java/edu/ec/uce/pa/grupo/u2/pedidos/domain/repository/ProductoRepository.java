package edu.ec.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Producto;

public interface ProductoRepository {

    // CREATE - JPA
    public void created(Producto producto);

    // READ - JPA
    public Optional<Producto> read(Integer id);

    // READ - JPQL
    public Optional<Producto> readByName(String nombre);
    public List<Producto> readAll();

    // READ - NATIVE QUERY
    public Optional<Producto> readByNameNative(String nombre);
    public List<Producto> readAllNative();

    // READ - NAMED QUERY
    public Optional<Producto> readByNombreNamed(String nombre);
    public Optional<Producto> readByPresentacionNamed(String presentacion);


    // READ - NAMED NATIVE QUERY
    public Optional<Producto> readByNombreNamedNative(String nombre);
    public Optional<Producto> readByPresentacionNamedNative(String presentacion);

    // UPDATE - JPA
    public void update(Producto producto);

    // DELETE - JPA
    public void delete(Integer id);
}