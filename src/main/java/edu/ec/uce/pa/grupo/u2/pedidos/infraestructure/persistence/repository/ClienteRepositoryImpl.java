package edu.ec.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.Optional;

import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Cliente;
import edu.ec.uce.pa.grupo.u2.pedidos.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped 
public class ClienteRepositoryImpl implements ClienteRepository {

    @Inject 
    private EntityManager entityManager;


    @Override
    public void created(Cliente cliente) {
        this.entityManager.persist(cliente);
    }

    @Override
     public Optional<Cliente> read(Integer id) {
        Cliente cliente = this.entityManager.find(Cliente.class, id);
        return Optional.ofNullable(cliente);
    }

    @Override
    public void update(Cliente cliente) {
        this.entityManager.merge(cliente);
    }

    @Override
    public void delete(Integer id) {
        Optional<Cliente> cliente = this.read(id);
        this.entityManager.remove(cliente);
    }

}
