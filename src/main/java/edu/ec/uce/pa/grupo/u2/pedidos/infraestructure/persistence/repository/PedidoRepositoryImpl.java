package edu.ec.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import edu.ec.uce.pa.grupo.u2.pedidos.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped 
public class PedidoRepositoryImpl implements PedidoRepository{

    //se programa el crud del pedido en la base de dato
    @Inject 
    private EntityManager entityManager; //Ya tiene metodos construidos por defectos no hacen falta programar sino usarlos 

    @Override
    public void created(Pedido pedido) {
        this.entityManager.persist(pedido);
    }

    @Override
    public Optional<Pedido> read(Integer id) {
        Pedido pedido = this.entityManager.find(Pedido.class, id);
        return Optional.ofNullable(pedido);
    }

    @Override
    public void update(Pedido pedido) {
        this.entityManager.merge(pedido);
    }

     @Override
    public void delete(Integer id) {
        Optional<Pedido> pedido = this.read(id);
        pedido.ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<Pedido> readByNumero(String numero) {
        TypedQuery<Pedido> query = this.entityManager
                .createQuery("SELECT p FROM Pedido p WHERE p.numero = :numeroVariable", Pedido.class);
        query.setParameter("numeroVariable", numero);
        return Optional.ofNullable(query.getSingleResultOrNull());

    }

     @Override
    public List<Pedido> readAll() {
        TypedQuery<Pedido> query = this.entityManager.createQuery(
                "SELECT p FROM Pedido p", Pedido.class);
        return query.getResultList();
    }

    // READ - NATIVE QUERY
    @Override
    public Optional<Pedido> readByNumeroNative(String numero) {
        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM pedidos p WHERE p.pedd_numero = :valor", Pedido.class);
        query.setParameter("valor", numero);
        Pedido resultado = (Pedido) query.getSingleResultOrNull();
        return Optional.ofNullable(resultado);
    }

    @Override
    public List<Pedido> readAllNative() {
        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM pedidos", Pedido.class);
        return query.getResultList();
    }

    // READ - NAMED QUERY
    @Override
    public Optional<Pedido> readByNumberNamed(String numero) {
        TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorNumero", Pedido.class);
        miQuery.setParameter("numero", numero);
        Pedido pedido = null;
        if (!miQuery.getResultList().isEmpty()) {
            pedido = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public Optional<Pedido> readByProductNamed(String producto) {
        TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorProducto", Pedido.class);
        miQuery.setParameter("producto", producto);
        Pedido pedido = null;
        if (!miQuery.getResultList().isEmpty()) {
            pedido = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    // ============== READ - NAMED NATIVE QUERY ============

    @Override
    public Optional<Pedido> readByNumberNamedNative(String numero) {
        TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery(
            "Pedido.buscarPorNumeroNamedNative", Pedido.class);
        miQuery.setParameter("numero", numero);
        Pedido pedido = null;
        if (!miQuery.getResultList().isEmpty()) {
            pedido = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public Optional<Pedido> readByProductNamedNative(String producto) {
        TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery(
            "Pedido.buscarPorProductoNamedNative", Pedido.class);
        miQuery.setParameter("producto", producto);
        Pedido pedido = null;
        if (!miQuery.getResultList().isEmpty()) {
            pedido = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }


}
