package com.duoc.pedidos.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "historial_eventos")
public class HistorialEvento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String pedidoId;
    private String estadoRecibido;
    private Integer ordenEsperado;
    private Integer ordenAnterior;
    private Boolean fueraDeOrden;
    private String hiloEjecucion;
    private Integer latenciaSimuladaMs;
    private LocalDateTime timestampProcesado;

    public HistorialEvento() {}

    public Long getId() { return id; }
    public String getPedidoId() { return pedidoId; }
    public void setPedidoId(String pedidoId) { this.pedidoId = pedidoId; }
    public String getEstadoRecibido() { return estadoRecibido; }
    public void setEstadoRecibido(String estadoRecibido) { this.estadoRecibido = estadoRecibido; }
    public Integer getOrdenEsperado() { return ordenEsperado; }
    public void setOrdenEsperado(Integer ordenEsperado) { this.ordenEsperado = ordenEsperado; }
    public Integer getOrdenAnterior() { return ordenAnterior; }
    public void setOrdenAnterior(Integer ordenAnterior) { this.ordenAnterior = ordenAnterior; }
    public Boolean getFueraDeOrden() { return fueraDeOrden; }
    public void setFueraDeOrden(Boolean fueraDeOrden) { this.fueraDeOrden = fueraDeOrden; }
    public String getHiloEjecucion() { return hiloEjecucion; }
    public void setHiloEjecucion(String hiloEjecucion) { this.hiloEjecucion = hiloEjecucion; }
    public Integer getLatenciaSimuladaMs() { return latenciaSimuladaMs; }
    public void setLatenciaSimuladaMs(Integer latenciaSimuladaMs) { this.latenciaSimuladaMs = latenciaSimuladaMs; }
    public LocalDateTime getTimestampProcesado() { return timestampProcesado; }
    public void setTimestampProcesado(LocalDateTime timestampProcesado) { this.timestampProcesado = timestampProcesado; }
}