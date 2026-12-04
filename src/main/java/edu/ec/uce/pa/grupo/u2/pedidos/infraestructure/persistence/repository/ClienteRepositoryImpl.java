package edu.ec.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Cliente;
import edu.ec.uce.pa.grupo.u2.pedidos.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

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
    public Optional<Cliente> readByCedula(String cedula) {
        TypedQuery<Cliente> query = this.entityManager
                .createQuery("SELECT c FROM Cliente c WHERE c.cedula = :cedulaVariable", Cliente.class);

        query.setParameter("cedulaVariable", cedula);

        return Optional.ofNullable(query.getSingleResultOrNull());
    }

    @Override
    public List<Cliente> readAll() {
        TypedQuery<Cliente> query = this.entityManager.createQuery(
                "SELECT c FROM Cliente c", Cliente.class);
        return query.getResultList();
    }


    // READ - NATIVE QUERY
    @Override
    public Optional<Cliente> readByCedulaNative(String cedula) {
        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM clientes c WHERE c.clie_cedula = :valor", Cliente.class);
        query.setParameter("valor", cedula);
        Cliente resultado = (Cliente) query.getSingleResultOrNull();
        return Optional.ofNullable(resultado);
    }

    @Override
    public List<Cliente> readAllNative() {
        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM clientes", Cliente.class);
        return query.getResultList();
    }

     // READ - NAMED QUERY
    @Override
    public Optional<Cliente> readByCedulaNamed(String cedula) {
        TypedQuery<Cliente> miQuery = this.entityManager.createNamedQuery("Cliente.buscarPorCedula", Cliente.class);
        miQuery.setParameter("cedula", cedula);
        Cliente cliente = null;
        if (!miQuery.getResultList().isEmpty()) {
            cliente = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(cliente);
    }

    @Override
    public Optional<Cliente> readByNombreNamed(String nombre) {
        TypedQuery<Cliente> miQuery = this.entityManager.createNamedQuery("Cliente.buscarPorNombre", Cliente.class);
        miQuery.setParameter("nombre", nombre);
        Cliente cliente = null;
        if (!miQuery.getResultList().isEmpty()) {
            cliente = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(cliente);
    }

    // ============== READ - NAMED NATIVE QUERY ============
    @Override
    public Optional<Cliente> readByCedulaNamedNative(String cedula) {
        TypedQuery<Cliente> miQuery = this.entityManager.createNamedQuery(
            "Cliente.buscarPorCedulaNamedNative", Cliente.class);
        miQuery.setParameter("cedula", cedula);
        Cliente cliente = null;
        if (!miQuery.getResultList().isEmpty()) {
            cliente = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(cliente);
    }

    @Override
    public Optional<Cliente> readByNombreNamedNative(String nombre) {
        TypedQuery<Cliente> miQuery = this.entityManager.createNamedQuery(
            "Cliente.buscarPorNombreNamedNative", Cliente.class);
        miQuery.setParameter("nombre", nombre);
        Cliente cliente = null;
        if (!miQuery.getResultList().isEmpty()) {
            cliente = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(cliente);
    }

    @Override
    public void update(Cliente cliente) {
        this.entityManager.merge(cliente);
    }

     @Override
    public void delete(Integer id) {
        Optional<Cliente> cliente = this.read(id);
        cliente.ifPresent(this.entityManager::remove);
    }

}
