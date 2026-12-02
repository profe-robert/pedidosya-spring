package com.duoc.pedidos.controller;

import com.duoc.pedidos.dto.EventoPedidoDTO;
import com.duoc.pedidos.model.HistorialEvento;
import com.duoc.pedidos.model.Pedido;
import com.duoc.pedidos.service.PedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@CrossOrigin(origins = "*")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @GetMapping
    public List<Pedido> listarPedidos() {
        return pedidoService.listarPedidos();
    }

    @GetMapping("/{id}/historial")
    public List<HistorialEvento> obtenerHistorial(@PathVariable String id) {
        return pedidoService.obtenerHistorial(id);
    }

    @PostMapping("/{id}/reiniciar")
    public Pedido reiniciarPedido(@PathVariable String id) {
        return pedidoService.reiniciarPedido(id);
    }

    @PostMapping("/{id}/estado")
    public ResponseEntity<?> cambiarEstado(@PathVariable String id, @RequestBody EventoPedidoDTO evento) {
        evento.setPedidoId(id);
        Pedido actualizado = pedidoService.procesarCambioEstadoSinOrden(evento);
        return ResponseEntity.ok(actualizado);
    }
}