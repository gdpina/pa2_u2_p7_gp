package edu.ec.uce.pa.grupo.u2.pedidos.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;

@NamedQueries({
    @NamedQuery(name = "Empleado.buscarPorCedula",query = "SELECT e FROM Empleado e WHERE e.cedula = :cedula"),
    @NamedQuery(name = "Empleado.buscarPorNombre",query = "SELECT e FROM Empleado e WHERE e.nombre = :nombre")
})

@NamedNativeQueries({
    @NamedNativeQuery(name = "Empleado.buscarPorCedulaNamedNative",query = "SELECT * FROM empleados e WHERE e.empl_cedula = :cedula",resultClass = Empleado.class),
    @NamedNativeQuery(name = "Empleado.buscarPorNombreNamedNative",query = "SELECT * FROM empleados e WHERE e.empl_nombre = :nombre",resultClass = Empleado.class)
})

@Entity //que esta clase es administrada por Jakarta Persistence API
@Table(name = "empleados") 
public class Empleado {

    @Id
    @SequenceGenerator(name = "empleado_seq" , sequenceName = "empleado_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "empleado_seq") 
    @Column(name = "empl_id") 
    private Integer id;

    @Column(name = "empl_nombre") 
    private String nombre;

    @Column(name = "empl_cedula") 
    private String cedula;

    @Column(name = "empl_cargo") 
    private String cargo;

    @Column(name = "empl_salario") 
    private double salario;
    
    @Override
    public String toString() {
        return "Empleado [id=" + id + ", nombre=" + nombre + ", cedula=" + cedula + ", cargo=" + cargo + ", salario="
                + salario + "]";
    }
    
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getCedula() {
        return cedula;
    }
    public void setCedula(String cedula) {
        this.cedula = cedula;
    }
    public String getCargo() {
        return cargo;
    }
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
    public double getSalario() {
        return salario;
    }
    public void setSalario(double salario) {
        this.salario = salario;
    }

}
