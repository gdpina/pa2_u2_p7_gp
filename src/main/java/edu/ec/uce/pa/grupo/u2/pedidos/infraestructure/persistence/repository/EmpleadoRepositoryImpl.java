package edu.ec.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Empleado;
import edu.ec.uce.pa.grupo.u2.pedidos.domain.repository.EmpleadoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped 
public class EmpleadoRepositoryImpl implements EmpleadoRepository{

    @Inject 
    private EntityManager entityManager;

    @Override
    public void created(Empleado empleado) {
        this.entityManager.persist(empleado);    
    }

   @Override
    public Optional<Empleado> read(Integer id) {
        Empleado empleado = this.entityManager.find(Empleado.class, id);
        return Optional.ofNullable(empleado);
    }

    @Override
    public Optional<Empleado> readByCedula(String cedula) {
        TypedQuery<Empleado> query = this.entityManager
                .createQuery("SELECT e FROM Empleado e WHERE e.cedula = :cedulaVariable", Empleado.class);
        query.setParameter("cedulaVariable", cedula);
        return Optional.ofNullable(query.getSingleResultOrNull());
    }

    @Override
    public List<Empleado> readAll() {
        TypedQuery<Empleado> query = this.entityManager.createQuery(
                "SELECT e FROM Empleado e", Empleado.class);
        return query.getResultList();
    }

    // READ - NATIVE QUERY
    @Override
    public Optional<Empleado> readByCedulaNative(String cedula) {
        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM empleados e WHERE e.empl_cedula = :valor", Empleado.class);
        query.setParameter("valor", cedula);
        Empleado resultado = (Empleado) query.getSingleResultOrNull();
        return Optional.ofNullable(resultado);
    }

    @Override
    public List<Empleado> readAllNative() {
        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM empleados", Empleado.class);
        return query.getResultList();
    }

    @Override
    public void update(Empleado empleado) {
        this.entityManager.merge(empleado);
    }

    @Override
    public void delete(Integer id) {
        Optional<Empleado> empleado = this.read(id);
        empleado.ifPresent(this.entityManager::remove);
    }

}
