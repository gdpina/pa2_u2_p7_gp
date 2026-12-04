package edu.ec.uce.pa.grupo.u2.pedidos.application;


import java.util.List;
import java.util.Optional;

import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Empleado;
import edu.ec.uce.pa.grupo.u2.pedidos.domain.repository.EmpleadoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped 
@Transactional 
public class EmpleadoService {

     @Inject
    private EmpleadoRepository empleadoRepository;

    // CREATE - JPA
    public void guardar(Empleado empleado) {
        this.empleadoRepository.created(empleado);
    }

    // READ - JPA
    public Optional<Empleado> buscarPorId(Integer id) {
        return this.empleadoRepository.read(id);
    }

    // READ - JPQL
    public Optional<Empleado> buscarPorCedula(String cedula) {
        return this.empleadoRepository.readByCedula(cedula);
    }

    public List<Empleado> listarTodo() {
        return this.empleadoRepository.readAll();
    }

    // READ - NATIVE QUERY
    public Optional<Empleado> buscarPorCedulaNative(String cedula) {
        return this.empleadoRepository.readByCedulaNative(cedula);
    }

    public List<Empleado> listarTodoNative() {
        return this.empleadoRepository.readAllNative();
    }

    // READ - NAMED QUERY
    public Optional<Empleado> buscarPorCedulaNamed(String cedula) {
        return this.empleadoRepository.readByCedulaNamed(cedula);
    }

    public Optional<Empleado> buscarPorNombreNamed(String nombre) {
        return this.empleadoRepository.readByNombreNamed(nombre);
    }

    // READ - NAMED NATIVE QUERY
    public Optional<Empleado> buscarPorCedulaNamedNative(String cedula) {
        return this.empleadoRepository.readByCedulaNamedNative(cedula);
    }

    public Optional<Empleado> buscarPorNombreNamedNative(String nombre) {
        return this.empleadoRepository.readByNombreNamedNative(nombre);
    }

    // UPDATE - JPA
    public void actualizar(Empleado empleado) {
        this.empleadoRepository.update(empleado);
    }

    // DELETE - JPA
    public void eliminar(Integer id) {
        this.empleadoRepository.delete(id);
    }
}