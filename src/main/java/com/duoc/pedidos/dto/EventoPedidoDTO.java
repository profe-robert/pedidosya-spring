package com.duoc.pedidos.dto;

public class EventoPedidoDTO {
    private String pedidoId;
    private String nuevoEstado;
    private Integer numeroPaso;

    public EventoPedidoDTO() {}

    public EventoPedidoDTO(String pedidoId, String nuevoEstado, Integer numeroPaso) {
        this.pedidoId = pedidoId;
        this.nuevoEstado = nuevoEstado;
        this.numeroPaso = numeroPaso;
    }

    public String getPedidoId() { return pedidoId; }
    public void setPedidoId(String pedidoId) { this.pedidoId = pedidoId; }
    public String getNuevoEstado() { return nuevoEstado; }
    public void setNuevoEstado(String nuevoEstado) { this.nuevoEstado = nuevoEstado; }
    public Integer getNumeroPaso() { return numeroPaso; }
    public void setNumeroPaso(Integer numeroPaso) { this.numeroPaso = numeroPaso; }
}