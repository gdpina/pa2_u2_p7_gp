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

    public void guardar(Distribuidor distribuidor){
        this.distribuidorRepository.created(distribuidor);
    }

    public Optional<Distribuidor> buscarPorId(Integer id) {
        return this.distribuidorRepository.read(id);
    }

    public Optional<Distribuidor> buscarPorRuc(String ruc) {
        return this.distribuidorRepository.readByRuc(ruc);
    }

    public List<Distribuidor> buscarTodos() {
        return this.distribuidorRepository.readAll();
    }

    public void actualizar(Distribuidor distribuidor){
        this.distribuidorRepository.update(distribuidor);
    }

    public void eliminar(Integer id){
        this.distribuidorRepository.delete(id);
    }

}
