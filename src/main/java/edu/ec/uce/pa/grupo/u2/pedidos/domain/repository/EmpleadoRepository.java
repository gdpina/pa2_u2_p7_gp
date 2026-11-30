package edu.ec.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.Optional;

import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Empleado;

public interface EmpleadoRepository {

     //Created
    public void created(Empleado empleado);

    //Read
    public Optional<Empleado> read(Integer id);
    
    //Update
    public void update(Empleado empleado);

    //Delete
    public void delete(Integer id);
}
