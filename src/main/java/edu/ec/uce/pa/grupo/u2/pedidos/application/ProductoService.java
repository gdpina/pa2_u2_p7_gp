package edu.ec.uce.pa.grupo.u2.pedidos.application;


import java.util.List;
import java.util.Optional;

import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Producto;
import edu.ec.uce.pa.grupo.u2.pedidos.domain.repository.ProductoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped 
@Transactional 
public class ProductoService {

    @Inject 
    private ProductoRepository productoRepository;

    public void guardar(Producto producto){
        this.productoRepository.created(producto);;
    }

    public Optional<Producto> buscarPorId(Integer id) {
        return this.productoRepository.read(id);
    }

    public Optional<Producto> buscarPorNombre(String nombre) {
        return this.productoRepository.readByName(nombre);
    }

    public List<Producto> buscarTodos() {
        return this.productoRepository.readAll();
    }

    public void actualizar(Producto producto){
        this.productoRepository.update(producto);
    }

    public void eliminar(Integer id){
        this.productoRepository.delete(id);
    }
}
