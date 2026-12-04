package edu.ec.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Distribuidor;
import edu.ec.uce.pa.grupo.u2.pedidos.domain.repository.DistribuidorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped 
public class DistribuidorRepositoryImpl implements DistribuidorRepository{

    @Inject 
    private EntityManager entityManager;
    
    @Override
    public void created(Distribuidor distribuidor) {
        this.entityManager.persist(distribuidor);
    }

    
    @Override
    public Optional<Distribuidor> read(Integer id) {
        Distribuidor distribuidor = this.entityManager.find(Distribuidor.class, id);
        return Optional.ofNullable(distribuidor);
    }

    @Override
    public Optional<Distribuidor> readByRuc(String ruc) {
        TypedQuery<Distribuidor> query = this.entityManager
                .createQuery("SELECT d FROM Distribuidor d WHERE d.ruc = :rucVariable", Distribuidor.class);
        query.setParameter("rucVariable", ruc);
        return Optional.ofNullable(query.getSingleResultOrNull());
    }

    @Override
    public List<Distribuidor> readAll() {
        TypedQuery<Distribuidor> query = this.entityManager.createQuery(
                "SELECT d FROM Distribuidor d", Distribuidor.class);
        return query.getResultList();
    }

    // READ - NATIVE QUERY
    @Override
    public Optional<Distribuidor> readByRucNative(String ruc) {
        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM distribuidores d WHERE d.dist_ruc = :valor", Distribuidor.class);
        query.setParameter("valor", ruc);
        Distribuidor resultado = (Distribuidor) query.getSingleResultOrNull();
        return Optional.ofNullable(resultado);
    }

    @Override
    public List<Distribuidor> readAllNative() {
        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM distribuidores", Distribuidor.class);
        return query.getResultList();
    }

     // READ - NAMED QUERY
    @Override
    public Optional<Distribuidor> readByRucNamed(String ruc) {
        TypedQuery<Distribuidor> miQuery = this.entityManager.createNamedQuery("Distribuidor.buscarPorRuc", Distribuidor.class);
        miQuery.setParameter("ruc", ruc);
        Distribuidor distribuidor = null;
        if (!miQuery.getResultList().isEmpty()) {
            distribuidor = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(distribuidor);
    }

    @Override
    public Optional<Distribuidor> readByNombreNamed(String nombre) {
        TypedQuery<Distribuidor> miQuery = this.entityManager.createNamedQuery("Distribuidor.buscarPorNombre", Distribuidor.class);
        miQuery.setParameter("nombre", nombre);
        Distribuidor distribuidor = null;
        if (!miQuery.getResultList().isEmpty()) {
            distribuidor = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(distribuidor);
    }

    // ============== READ - NAMED NATIVE QUERY ============

    @Override
    public Optional<Distribuidor> readByRucNamedNative(String ruc) {
        TypedQuery<Distribuidor> miQuery = this.entityManager.createNamedQuery(
            "Distribuidor.buscarPorRucNamedNative", Distribuidor.class);
        miQuery.setParameter("ruc", ruc);
        Distribuidor distribuidor = null;
        if (!miQuery.getResultList().isEmpty()) {
            distribuidor = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(distribuidor);
    }

    @Override
    public Optional<Distribuidor> readByNombreNamedNative(String nombre) {
        TypedQuery<Distribuidor> miQuery = this.entityManager.createNamedQuery(
            "Distribuidor.buscarPorNombreNamedNative", Distribuidor.class);
        miQuery.setParameter("nombre", nombre);
        Distribuidor distribuidor = null;
        if (!miQuery.getResultList().isEmpty()) {
            distribuidor = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(distribuidor);
    }
    
    @Override
    public void update(Distribuidor distribuidor) {
        this.entityManager.merge(distribuidor);
    }

     @Override
    public void delete(Integer id) {
        Optional<Distribuidor> distribuidor = this.read(id);
        distribuidor.ifPresent(this.entityManager::remove);
    }

}
