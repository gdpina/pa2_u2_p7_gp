package edu.ec.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Pedido;

public interface PedidoRepository {

    // ==================== CREATE - JPA ====================
    public void created(Pedido pedido);

    // ===================== READ - JPA =====================
    public Optional<Pedido> read(Integer id);

    // ===================== READ - JPQL ====================
    public Optional<Pedido> readByNumber(String numero);

    public List<Pedido> readAll();

    // ================= READ - NATIVE QUERY ================
    public Optional<Pedido> readByNumberNative(String numero);

    public List<Pedido> readAllNative();

    //====================

    public Optional<Pedido> readByNumberNamed(String numero);

    public List<Pedido> readAllNamed();

    public Optional<Pedido> readByProductNamed(String producto);
    
    // ==================== UPDATE - JPA ====================
    public void update(Pedido pedido);

    // ==================== DELETE - JPA ====================
    public void delete(Integer id);


}
