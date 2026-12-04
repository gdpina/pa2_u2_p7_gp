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
    @NamedQuery(name = "Producto.buscarPorNombre",query = "SELECT p FROM Producto p WHERE p.nombre = :nombre"),
    @NamedQuery(name = "Producto.buscarPorPresentacion",query = "SELECT p FROM Producto p WHERE p.presentacion = :presentacion")
})

@NamedNativeQueries({
    @NamedNativeQuery(name = "Producto.buscarPorNombreNamedNative",query = "SELECT * FROM productos p WHERE p.prod_nombre = :nombre",resultClass = Producto.class),
    @NamedNativeQuery(name = "Producto.buscarPorPresentacionNamedNative",query = "SELECT * FROM productos p WHERE p.prod_presentacion = :presentacion",resultClass = Producto.class)
})

@Entity //que esta clase es administrada por Jakarta Persistence API
@Table(name = "productos")
public class Producto {

    @Id
    @SequenceGenerator(name = "producto_seq" , sequenceName = "producto_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "producto_seq") 
    @Column(name = "prod_id") 
    private Integer id;

    @Column(name = "prod_nombre") 
    private String nombre;

    @Column(name = "prod_precio") 
    private double precio;

    @Column(name = "prod_stock") 
    private Integer stock;

    @Column(name = "prod_presentacion") 
    private String presentacion;
    
    @Override
    public String toString() {
        return "Producto [id=" + id + ", nombre=" + nombre + ", precio=" + precio + ", stock=" + stock
                + ", presentacion=" + presentacion + "]";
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
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public Integer getStock() {
        return stock;
    }
    public void setStock(Integer stock) {
        this.stock = stock;
    }
    public String getPresentacion() {
        return presentacion;
    }
    public void setPresentacion(String presentacion) {
        this.presentacion = presentacion;
    }
    
}
