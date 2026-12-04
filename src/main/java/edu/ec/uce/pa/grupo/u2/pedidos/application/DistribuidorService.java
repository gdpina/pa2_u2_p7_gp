package edu.ec.uce.pa.grupo.u2.pedidos.application;


import java.util.List;
import java.util.Optional;

import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Distribuidor;
import edu.ec.uce.pa.grupo.u2.pedidos.domain.repository.DistribuidorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped 
@Transactional 
public class DistribuidorService {

     @Inject
    private DistribuidorRepository distribuidorRepository;

    // CREATE - JPA
    public void guardar(Distribuidor distribuidor) {
        this.distribuidorRepository.created(distribuidor);
    }

    // READ - JPA
    public Optional<Distribuidor> buscarPorId(Integer id) {
        return this.distribuidorRepository.read(id);
    }

    // READ - JPQL
    public Optional<Distribuidor> buscarPorRuc(String ruc) {
        return this.distribuidorRepository.readByRuc(ruc);
    }

    public List<Distribuidor> listarTodo() {
        return this.distribuidorRepository.readAll();
    }

    // READ - NATIVE QUERY
    public Optional<Distribuidor> buscarPorRucNative(String ruc) {
        return this.distribuidorRepository.readByRucNative(ruc);
    }

    public List<Distribuidor> listarTodoNative() {
        return this.distribuidorRepository.readAllNative();
    }

    // READ - NAMED QUERY
    public Optional<Distribuidor> buscarPorRucNamed(String ruc) {
        return this.distribuidorRepository.readByRucNamed(ruc);
    }

    public Optional<Distribuidor> buscarPorNombreNamed(String nombre) {
        return this.distribuidorRepository.readByNombreNamed(nombre);
    }

    // READ - NAMED NATIVE QUERY 
    public Optional<Distribuidor> buscarPorRucNamedNative(String ruc) {
        return this.distribuidorRepository.readByRucNamedNative(ruc);
    }

    public Optional<Distribuidor> buscarPorNombreNamedNative(String nombre) {
        return this.distribuidorRepository.readByNombreNamedNative(nombre);
    }

    // UPDATE - JPA
    public void actualizar(Distribuidor distribuidor) {
        this.distribuidorRepository.update(distribuidor);
    }

    // DELETE - JPA
    public void eliminar(Integer id) {
        this.distribuidorRepository.delete(id);
    }
}
