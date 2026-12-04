package edu.ec.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import edu.ec.uce.pa.grupo.u2.pedidos.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@ApplicationScoped 
public class PedidoRepositoryImpl implements PedidoRepository{

    //se programa el crud del pedido en la base de dato
    @Inject 
    private EntityManager entityManager; //Ya tiene metodos construidos por defectos no hacen falta programar sino usarlos 

    // ==================== CREATE - JPA ====================
    @Override
    public void created(Pedido pedido) {
        this.entityManager.persist(pedido);
    }

    // ===================== READ - JPA =====================
    @Override
    public Optional<Pedido> read(Integer id) {
        Pedido pedido = this.entityManager.find(Pedido.class,id);
        return Optional.ofNullable(pedido);
    }

    // ==================== READ - JPQL =====================
    @Override
    public Optional<Pedido> readByNumber(String numero) {
        TypedQuery<Pedido> query = this.entityManager
                .createQuery("SELECT p FROM Pedido p WHERE p.numero = :numeroVariable", Pedido.class);
        query.setParameter("numeroVariable", numero);
        Pedido pedido = null;
        if (!query.getResultList().isEmpty()) {
            pedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public List<Pedido> readAll() {
        TypedQuery<Pedido> query = this.entityManager.createQuery("SELECT p FROM Pedido p", Pedido.class);

        return query.getResultList();
    }

     // ================ READ - NATIVE QUERY =================
    @Override
    public Optional<Pedido> readByNumberNative(String numero) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM pedidos p WHERE p.pedd_numero = :numero", Pedido.class);

        myQuery.setParameter("numero", numero);
        Pedido pedido = (Pedido) myQuery.getSingleResultOrNull();
        return Optional.ofNullable(pedido);
    }

    @Override
    public List<Pedido> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM pedidos", Pedido.class);

        return (List<Pedido>) myQuery.getResultList();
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
    public Optional<Pedido> readByNumberNamed(String numero) {
        TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorNumero",Pedido.class);
        miQuery.setParameter("numero", numero);
        Pedido pedido = null;
        if (!miQuery.getResultList().isEmpty()) {
            pedido = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public Optional<Pedido> readByProductNamed(String producto) {
        TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorProducto",Pedido.class);
        miQuery.setParameter("producto", producto);
        Pedido pedido = null;
        if (!miQuery.getResultList().isEmpty()) {
            pedido = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    
    @Override
    public Optional<Pedido> readByNumberNamedNative(String numero) {
    TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorNumeroNamedNative", Pedido.class );
        miQuery.setParameter("numero", numero);
        Pedido pedido = null;
        if (!miQuery.getResultList().isEmpty()) {
            pedido = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public Optional<Pedido> readByProductNamedNative(String producto) {
        TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorProductoNamedNative", Pedido.class);
        miQuery.setParameter("producto", producto);
        Pedido pedido = null;
        if (!miQuery.getResultList().isEmpty()) {
            pedido = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public Optional<Pedido> readByNumberCriteria(String numero) {

        // 1.Creamos la Clase que va a construir la consulta
        CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();

        // 2. Definir qué me va a responder la consulta
        CriteriaQuery<Pedido> myQuery = myBuilder.createQuery(Pedido.class);

        // 3. Definimos la tabla a la que vamos a consultar
        Root<Pedido> entidad = myQuery.from(Pedido.class);

        // 4. Definimos las condiciones de la consulta
        // Cada condición es un predicado, y se puede concatenar con and() o or()
            
        Predicate condicion = myBuilder.equal(entidad.get("numero"), numero);

        // 5. Definimos el SELECT de la consulta
        myQuery.select(entidad).where(condicion);

        TypedQuery<Pedido> query = this.entityManager.createQuery(myQuery);
        Pedido pedido = null;
        if (!query.getResultList().isEmpty()) {
            pedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public List<Pedido> readAllFiltros(String numero, String producto, Double precioMinimo) {
     // 1.Creamos la Clase que va a construir la consulta
        CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();

        // 2. Definir qué me va a responder la consulta
        CriteriaQuery<Pedido> myQuery = myBuilder.createQuery(Pedido.class);

        // 3. Definimos la tabla a la que vamos a consultar
        Root<Pedido> entidad = myQuery.from(Pedido.class);

        List<Predicate> condiciones = new ArrayList<>();

        if(numero != null){

        //numero = numero
        Predicate condicionNumero = myBuilder.equal(entidad.get("numero"), numero);
        condiciones.add(condicionNumero);
        }

        if(producto != null){
        //producto like %producto%
        Predicate condicionProducto = myBuilder.like(entidad.get("producto"), "%" + producto + "%");
        condiciones.add(condicionProducto);
        }

        if(precioMinimo != null){
        //precio >= precioMinimo
        Predicate condicionPrecio = myBuilder.greaterThanOrEqualTo(entidad.get("precio"), precioMinimo);
        condiciones.add(condicionPrecio);
        }
        // 5. Definimos el SELECT de la consulta
        myQuery.select(entidad).where(condiciones);

        TypedQuery<Pedido> query = this.entityManager.createQuery(myQuery);
        
        return query.getResultList() ;

  }

}
