package edu.ec.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Distribuidor;

public interface DistribuidorRepository {

     //Created
    public void created(Distribuidor distribuidor);

    //READ
    public Optional<Distribuidor> read(Integer id);

    public Optional<Distribuidor> readByRuc(String ruc);

    public List<Distribuidor> readAll();

    //Update
    public void update(Distribuidor distribuidor);

    //Delete
    public void delete(Integer id);

}
