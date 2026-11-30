package edu.ec.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.Optional;

import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Venta;
import edu.ec.uce.pa.grupo.u2.pedidos.domain.repository.VentaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped 
public class VentaRepositoryImpl implements VentaRepository{

    @Inject 
    private EntityManager entityManager;

    @Override
    public void created(Venta venta) {
        this.entityManager.persist(venta);    
    }

    @Override
    public Optional<Venta> read(Integer id) {
        Venta venta = this.entityManager.find(Venta.class, id);
        return Optional.ofNullable(venta);
    }

    @Override
    public void update(Venta venta) {
        this.entityManager.merge(venta);
    }

    @Override
    public void delete(Integer id) {
        Optional<Venta> venta = this.read(id);
        this.entityManager.remove(venta);
    }


}
