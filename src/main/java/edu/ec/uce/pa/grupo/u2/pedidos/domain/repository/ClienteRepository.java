package edu.ec.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Cliente;

public interface ClienteRepository {

    //Created
    public void created(Cliente cliente);

    //READ
    public Optional<Cliente> read(Integer id);

    public Optional<Cliente> readByCedula(String cedula);

    public List<Cliente> readAll();
    
    //Update
    public void update(Cliente cliente);

    //Delete
    public void delete(Integer id);
}
