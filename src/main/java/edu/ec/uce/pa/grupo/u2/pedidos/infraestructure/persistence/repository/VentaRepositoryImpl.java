package edu.ec.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Venta;
import edu.ec.uce.pa.grupo.u2.pedidos.domain.repository.VentaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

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
    public Optional<Venta> readByNumber(String numeroVenta) {
        TypedQuery<Venta> query = this.entityManager
                .createQuery("SELECT v FROM Venta v WHERE v.numeroVenta = :numeroVariable", Venta.class);
        query.setParameter("numeroVariable", numeroVenta);
        return Optional.ofNullable(query.getSingleResultOrNull());
    }

   @Override
    public List<Venta> readAll() {
        TypedQuery<Venta> query = this.entityManager.createQuery(
                "SELECT v FROM Venta v", Venta.class);
        return query.getResultList();
    }

    // READ - NATIVE QUERY
    @Override
    public Optional<Venta> readByNumberNative(String numeroVenta) {
        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM ventas v WHERE v.vent_numeroVenta = :valor", Venta.class);
        query.setParameter("valor", numeroVenta);
        Venta resultado = (Venta) query.getSingleResultOrNull();
        return Optional.ofNullable(resultado);
    }

    @Override
    public List<Venta> readAllNative() {
        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM ventas", Venta.class);
        return query.getResultList();
    }

    // READ - NAMED QUERY
    @Override
    public Optional<Venta> readByNumeroNamed(String numeroVenta) {
        TypedQuery<Venta> miQuery = this.entityManager.createNamedQuery("Venta.buscarPorNumero", Venta.class);
        miQuery.setParameter("numeroVenta", numeroVenta);
        Venta venta = null;
        if (!miQuery.getResultList().isEmpty()) {
            venta = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(venta);
    }

    @Override
    public Optional<Venta> readByEstadoNamed(String estado) {
        TypedQuery<Venta> miQuery = this.entityManager.createNamedQuery("Venta.buscarPorEstado", Venta.class);
        miQuery.setParameter("estado", estado);
        Venta venta = null;
        if (!miQuery.getResultList().isEmpty()) {
            venta = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(venta);
    }

    // ============== READ - NAMED NATIVE QUERY ============
    @Override
    public Optional<Venta> readByNumeroNamedNative(String numeroVenta) {
        TypedQuery<Venta> miQuery = this.entityManager.createNamedQuery(
            "Venta.buscarPorNumeroNamedNative", Venta.class);
        miQuery.setParameter("numeroVenta", numeroVenta);
        Venta venta = null;
        if (!miQuery.getResultList().isEmpty()) {
            venta = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(venta);
    }

    @Override
    public Optional<Venta> readByEstadoNamedNative(String estado) {
        TypedQuery<Venta> miQuery = this.entityManager.createNamedQuery(
            "Venta.buscarPorEstadoNamedNative", Venta.class);
        miQuery.setParameter("estado", estado);
        Venta venta = null;
        if (!miQuery.getResultList().isEmpty()) {
            venta = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(venta);
    }
    
    @Override
    public void update(Venta venta) {
        this.entityManager.merge(venta);
    }

    @Override
    public void delete(Integer id) {
        Optional<Venta> venta = this.read(id);
        venta.ifPresent(this.entityManager::remove);
    }


}
