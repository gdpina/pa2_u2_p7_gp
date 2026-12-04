package edu.ec.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Producto;
import edu.ec.uce.pa.grupo.u2.pedidos.domain.repository.ProductoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped 
public class ProductoRepositoryImpl implements ProductoRepository{

    @Inject 
    private EntityManager entityManager;

    @Override
    public void created(Producto producto) {
        this.entityManager.persist(producto);
    }

    @Override
    public Optional<Producto> read(Integer id) {
        Producto producto = this.entityManager.find(Producto.class, id);
        return Optional.ofNullable(producto);
    }

    @Override
    public Optional<Producto> readByName(String nombre) {
        TypedQuery<Producto> query = this.entityManager
                .createQuery("SELECT p FROM Producto p WHERE p.nombre = :nombreVariable", Producto.class);
        query.setParameter("nombreVariable", nombre);
        return Optional.ofNullable(query.getSingleResultOrNull());
    }

    @Override
    public List<Producto> readAll() {
        TypedQuery<Producto> query = this.entityManager.createQuery(
                "SELECT p FROM Producto p", Producto.class);
        return query.getResultList();
    }

    // READ - NATIVE QUERY
    @Override
    public Optional<Producto> readByNameNative(String nombre) {
        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM productos p WHERE p.prod_nombre = :valor", Producto.class);
        query.setParameter("valor", nombre);
        Producto resultado = (Producto) query.getSingleResultOrNull();
        return Optional.ofNullable(resultado);
    }

    @Override
    public List<Producto> readAllNative() {
        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM productos", Producto.class);
        return query.getResultList();
    }

    // READ - NAMED QUERY
    @Override
    public Optional<Producto> readByNombreNamed(String nombre) {
        TypedQuery<Producto> miQuery = this.entityManager.createNamedQuery("Producto.buscarPorNombre", Producto.class);
        miQuery.setParameter("nombre", nombre);
        Producto producto = null;
        if (!miQuery.getResultList().isEmpty()) {
            producto = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(producto);
    }

    @Override
    public Optional<Producto> readByPresentacionNamed(String presentacion) {
        TypedQuery<Producto> miQuery = this.entityManager.createNamedQuery("Producto.buscarPorPresentacion", Producto.class);
        miQuery.setParameter("presentacion", presentacion);
        Producto producto = null;
        if (!miQuery.getResultList().isEmpty()) {
            producto = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(producto);
    }

    // ============== READ - NAMED NATIVE QUERY ============
    @Override
    public Optional<Producto> readByNombreNamedNative(String nombre) {
        TypedQuery<Producto> miQuery = this.entityManager.createNamedQuery(
            "Producto.buscarPorNombreNamedNative", Producto.class);
        miQuery.setParameter("nombre", nombre);
        Producto producto = null;
        if (!miQuery.getResultList().isEmpty()) {
            producto = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(producto);
    }

    @Override
    public Optional<Producto> readByPresentacionNamedNative(String presentacion) {
        TypedQuery<Producto> miQuery = this.entityManager.createNamedQuery(
            "Producto.buscarPorPresentacionNamedNative", Producto.class);
        miQuery.setParameter("presentacion", presentacion);
        Producto producto = null;
        if (!miQuery.getResultList().isEmpty()) {
            producto = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(producto);
    }

    @Override
    public void update(Producto producto) {
        this.entityManager.merge(producto);
    }

    @Override
    public void delete(Integer id) {
        Optional<Producto> producto = this.read(id);
        producto.ifPresent(this.entityManager::remove);
    }

}
