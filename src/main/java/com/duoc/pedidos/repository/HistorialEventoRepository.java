package com.duoc.pedidos.repository;

import com.duoc.pedidos.model.HistorialEvento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HistorialEventoRepository extends JpaRepository<HistorialEvento, Long> {
    List<HistorialEvento> findByPedidoIdOrderByIdAsc(String pedidoId);
    void deleteByPedidoId(String pedidoId);
}