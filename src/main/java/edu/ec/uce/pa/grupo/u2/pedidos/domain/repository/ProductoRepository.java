package edu.ec.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Producto;

public interface ProductoRepository {

     //Created
    public void created(Producto producto);

    //Read
    public Optional<Producto> read(Integer id);

    public Optional<Producto> readByName(String nombre);

    public List<Producto> readAll();
    
    //Update
    public void update(Producto producto);

    //Delete
    public void delete(Integer id);
}
