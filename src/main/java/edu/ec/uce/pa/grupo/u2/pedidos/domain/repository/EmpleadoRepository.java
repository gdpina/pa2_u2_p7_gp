package edu.ec.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Empleado;

public interface EmpleadoRepository {
    
    // CREATE - JPA
    public void created(Empleado empleado);

    // READ - JPA
    public Optional<Empleado> read(Integer id);

    // READ - JPQL
    public Optional<Empleado> readByCedula(String cedula);
    public List<Empleado> readAll();

    // READ - NATIVE QUERY
    public Optional<Empleado> readByCedulaNative(String cedula);
    public List<Empleado> readAllNative();

    // READ _ NAMED QUERY
    public Optional<Empleado> readByCedulaNamed(String cedula);
    public Optional<Empleado> readByNombreNamed(String nombre);

    // READ - NAMED NATIVE QUERY
    public Optional<Empleado> readByCedulaNamedNative(String cedula);
    public Optional<Empleado> readByNombreNamedNative(String nombre);

    // UPDATE - JPA
    public void update(Empleado empleado);

    // DELETE - JPA
    public void delete(Integer id);
}