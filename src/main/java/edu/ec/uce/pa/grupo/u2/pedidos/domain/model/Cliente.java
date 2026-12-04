package edu.ec.uce.pa.grupo.u2.pedidos.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;

@NamedQueries({
    @NamedQuery(name = "Cliente.buscarPorCedula",query = "SELECT c FROM Cliente c WHERE c.cedula = :cedula"),
    @NamedQuery(name = "Cliente.buscarPorNombre",query = "SELECT c FROM Cliente c WHERE c.nombre = :nombre")
})

@NamedNativeQueries({
    @NamedNativeQuery(name = "Cliente.buscarPorCedulaNamedNative",query = "SELECT * FROM clientes c WHERE c.clie_cedula = :cedula",resultClass = Cliente.class),
    @NamedNativeQuery(name = "Cliente.buscarPorNombreNamedNative",query = "SELECT * FROM clientes c WHERE c.clie_nombre = :nombre",resultClass = Cliente.class)
})

@Entity //que esta clase es administrada por Jakarta Persistence API
@Table(name = "clientes")
public class Cliente {

    @Id
    @SequenceGenerator(name = "cliente_seq" , sequenceName = "cliente_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "cliente_seq") 
    @Column(name = "clie_id") 
    private Integer id;

    @Column(name = "clie_nombre")
    private String nombre;

    @Column(name = "clie_cedula")
    private String cedula;

    @Column(name = "clie_telefono")
    private String telefono;

    @Column(name = "clie_direccion")
    private String direccion;

    @Override
    public String toString() {
        return "Cliente [id=" + id + ", nombre=" + nombre + ", cedula=" + cedula + ", telefono=" + telefono
                + ", direccion=" + direccion + "]";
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
    public String getTelefono() {
        return telefono;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    

}
