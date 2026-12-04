package edu.ec.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Cliente;

public interface ClienteRepository {

    // CREATE - JPA
    public void created(Cliente cliente);

    // READ - JPA
    public Optional<Cliente> read(Integer id);

    // READ - JPQL
    public Optional<Cliente> readByCedula(String cedula);
    public List<Cliente> readAll();

    // READ - NATIVE QUERY
    public Optional<Cliente> readByCedulaNative(String cedula);
    public List<Cliente> readAllNative();

    //READ - NAMED QUERY
    public Optional<Cliente> readByCedulaNamed(String cedula);
    public Optional<Cliente> readByNombreNamed(String nombre);

    // READ - NAMED NATIVE QUERY
    public Optional<Cliente> readByCedulaNamedNative(String cedula);
    public Optional<Cliente> readByNombreNamedNative(String nombre);

    // UPDATE - JPA
    public void update(Cliente cliente);

    // DELETE - JPA
    public void delete(Integer id);
}