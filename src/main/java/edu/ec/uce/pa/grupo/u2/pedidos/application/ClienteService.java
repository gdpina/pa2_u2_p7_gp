package edu.ec.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Cliente;
import edu.ec.uce.pa.grupo.u2.pedidos.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped 
@Transactional 
public class ClienteService {

    @Inject
    private ClienteRepository clienteRepository;

    // CREATE - JPA
    public void guardar(Cliente cliente) {
        this.clienteRepository.created(cliente);
    }

    // READ - JPA
    public Optional<Cliente> buscarPorId(Integer id) {
        return this.clienteRepository.read(id);
    }

    // READ - JPQL
    public Optional<Cliente> buscarPorCedula(String cedula) {
        return this.clienteRepository.readByCedula(cedula);
    }

    public List<Cliente> listarTodo() {
        return this.clienteRepository.readAll();
    }

    // READ - NATIVE QUERY
    public Optional<Cliente> buscarPorCedulaNative(String cedula) {
        return this.clienteRepository.readByCedulaNative(cedula);
    }

    public List<Cliente> listarTodoNative() {
        return this.clienteRepository.readAllNative();
    }

    //READ - NAMED QUERY
    public Optional<Cliente> buscarPorCedulaNamed(String cedula) {
        return this.clienteRepository.readByCedulaNamed(cedula);
    }

    public Optional<Cliente> buscarPorNombreNamed(String nombre) {
        return this.clienteRepository.readByNombreNamed(nombre);
    }

    // ============== READ - NAMED NATIVE QUERY ============
    public Optional<Cliente> buscarPorCedulaNamedNative(String cedula) {
        return this.clienteRepository.readByCedulaNamedNative(cedula);
    }

    public Optional<Cliente> buscarPorNombreNamedNative(String nombre) {
        return this.clienteRepository.readByNombreNamedNative(nombre);
    }
    
    // UPDATE - JPA
    public void actualizar(Cliente cliente) {
        this.clienteRepository.update(cliente);
    }

    // DELETE - JPA
    public void eliminar(Integer id) {
        this.clienteRepository.delete(id);
    }
}