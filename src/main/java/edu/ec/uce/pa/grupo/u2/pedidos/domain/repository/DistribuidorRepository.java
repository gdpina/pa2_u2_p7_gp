package edu.ec.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Distribuidor;

public interface DistribuidorRepository {

    // CREATE - JPA
    public void created(Distribuidor distribuidor);

    // READ - JPA
    public Optional<Distribuidor> read(Integer id);

    // READ - JPQL
    public Optional<Distribuidor> readByRuc(String ruc);
    public List<Distribuidor> readAll();

    // READ - NATIVE QUERY
    public Optional<Distribuidor> readByRucNative(String ruc);
    public List<Distribuidor> readAllNative();

    // READ - NAMED QUERY
    public Optional<Distribuidor> readByRucNamed(String ruc);
    public Optional<Distribuidor> readByNombreNamed(String nombre);

    // READ - NAMED NATIVE QUERY
    public Optional<Distribuidor> readByRucNamedNative(String ruc);
    public Optional<Distribuidor> readByNombreNamedNative(String nombre);

    // UPDATE - JPA
    public void update(Distribuidor distribuidor);

    // DELETE - JPA
    public void delete(Integer id);
}