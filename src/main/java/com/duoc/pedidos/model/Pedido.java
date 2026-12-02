package com.duoc.pedidos.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    private String id;

    private String cliente;
    private String restaurante;
    private String items;
    private Integer total;
    private String estadoActual;
    private Integer secuenciaActual;
    private Boolean flujoCorrupto;
    private LocalDateTime ultimaActualizacion;

    public Pedido() {}

    public Pedido(String id, String cliente, String restaurante, String items, Integer total) {
        this.id = id;
        this.cliente = cliente;
        this.restaurante = restaurante;
        this.items = items;
        this.total = total;
        this.estadoActual = "CREADO";
        this.secuenciaActual = 1;
        this.flujoCorrupto = false;
        this.ultimaActualizacion = LocalDateTime.now();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }
    public String getRestaurante() { return restaurante; }
    public void setRestaurante(String restaurante) { this.restaurante = restaurante; }
    public String getItems() { return items; }
    public void setItems(String items) { this.items = items; }
    public Integer getTotal() { return total; }
    public void setTotal(Integer total) { this.total = total; }
    public String getEstadoActual() { return estadoActual; }
    public void setEstadoActual(String estadoActual) { this.estadoActual = estadoActual; }
    public Integer getSecuenciaActual() { return secuenciaActual; }
    public void setSecuenciaActual(Integer secuenciaActual) { this.secuenciaActual = secuenciaActual; }
    public Boolean getFlujoCorrupto() { return flujoCorrupto; }
    public void setFlujoCorrupto(Boolean flujoCorrupto) { this.flujoCorrupto = flujoCorrupto; }
    public LocalDateTime getUltimaActualizacion() { return ultimaActualizacion; }
    public void setUltimaActualizacion(LocalDateTime ultimaActualizacion) { this.ultimaActualizacion = ultimaActualizacion; }
}