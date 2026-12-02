package com.duoc.pedidos.service;

import com.duoc.pedidos.dto.EventoPedidoDTO;
import com.duoc.pedidos.model.HistorialEvento;
import com.duoc.pedidos.model.Pedido;
import com.duoc.pedidos.repository.HistorialEventoRepository;
import com.duoc.pedidos.repository.PedidoRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Random;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final HistorialEventoRepository historialRepository;
    private final Random random = new Random();

    public PedidoService(PedidoRepository pedidoRepository, HistorialEventoRepository historialRepository) {
        this.pedidoRepository = pedidoRepository;
        this.historialRepository = historialRepository;
    }

    @PostConstruct
    public void initData() {
        if (pedidoRepository.count() == 0) {
            pedidoRepository.save(new Pedido("PED-101", "Camila Soto", "Burger King - Providencia", "2x Whopper Doble + Papas", 14990));
            pedidoRepository.save(new Pedido("PED-102", "Matías Rojas", "Sushi House - Ñuñoa", "40 Piezas Tempura Mix", 18500));
            pedidoRepository.save(new Pedido("PED-103", "Valentina Díaz", "Pizzería Tiramisú", "Pizza Pepperoni Familiar", 16200));
        }
    }

    public List<Pedido> listarPedidos() {
        return pedidoRepository.findAll();
    }

    public List<HistorialEvento> obtenerHistorial(String pedidoId) {
        return historialRepository.findByPedidoIdOrderByIdAsc(pedidoId);
    }

    @Transactional
    public Pedido reiniciarPedido(String pedidoId) {
        historialRepository.deleteByPedidoId(pedidoId);
        Pedido pedido = pedidoRepository.findById(pedidoId).orElseThrow();
        pedido.setEstadoActual("CREADO");
        pedido.setSecuenciaActual(1);
        pedido.setFlujoCorrupto(false);
        pedido.setUltimaActualizacion(LocalDateTime.now());

        registrarEventoEnHistorial(pedidoId, "CREADO", 1, 0, false, 0);
        return pedidoRepository.save(pedido);
    }

    public Pedido procesarCambioEstadoSinOrden(EventoPedidoDTO evento) {
        int latenciaMs = 100 + random.nextInt(1700);
        try {
            Thread.sleep(latenciaMs);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return aplicarEstadoEnBaseDeDatos(evento, latenciaMs);
    }

    public synchronized Pedido aplicarEstadoEnBaseDeDatos(EventoPedidoDTO evento, int latenciaMs) {
        Pedido pedido = pedidoRepository.findById(evento.getPedidoId())
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado: " + evento.getPedidoId()));

        int pasoAnterior = pedido.getSecuenciaActual();
        int pasoNuevo = evento.getNumeroPaso();

        boolean fueraDeOrden = (pasoNuevo != pasoAnterior + 1) && !(pasoAnterior == 1 && pasoNuevo == 1);

        if (fueraDeOrden) {
            pedido.setFlujoCorrupto(true);
        }

        pedido.setEstadoActual(evento.getNuevoEstado());
        pedido.setSecuenciaActual(pasoNuevo);
        pedido.setUltimaActualizacion(LocalDateTime.now());

        registrarEventoEnHistorial(evento.getPedidoId(), evento.getNuevoEstado(), pasoNuevo, pasoAnterior, fueraDeOrden, latenciaMs);
        imprimirTrazaGraficaConsola(evento, pasoAnterior, fueraDeOrden, latenciaMs);

        return pedidoRepository.save(pedido);
    }

    private void registrarEventoEnHistorial(String pedidoId, String estado, int pasoNuevo, int pasoAnterior, boolean fueraDeOrden, int latenciaMs) {
        HistorialEvento hist = new HistorialEvento();
        hist.setPedidoId(pedidoId);
        hist.setEstadoRecibido(estado);
        hist.setOrdenEsperado(pasoNuevo);
        hist.setOrdenAnterior(pasoAnterior);
        hist.setFueraDeOrden(fueraDeOrden);
        hist.setHiloEjecucion(Thread.currentThread().getName());
        hist.setLatenciaSimuladaMs(latenciaMs);
        hist.setTimestampProcesado(LocalDateTime.now());
        historialRepository.save(hist);
    }

    private void imprimirTrazaGraficaConsola(EventoPedidoDTO evento, int pasoAnterior, boolean fueraDeOrden, int latenciaMs) {
        String hora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss.SSS"));
        String hilo = Thread.currentThread().getName();

        if (fueraDeOrden) {
            System.out.println("\n\u001B[31m╔══════════════════════════════════════════════════════════════════════════╗");
            System.out.printf("║ [!] ERROR DE FLUJO DETECTADO (RACE CONDITION) - %s              ║%n", hora);
            System.out.printf("║ Pedido: %-10s | Hilo: %-22s | Latencia: %4dms    ║%n", evento.getPedidoId(), hilo, latenciaMs);
            System.out.printf("║ Transición INVÁLIDA: Paso %d  --->  Paso %d (%-12s)                 ║%n",
                    pasoAnterior, evento.getNumeroPaso(), evento.getNuevoEstado());
            System.out.println("╚══════════════════════════════════════════════════════════════════════════╝\u001B[0m");
        } else {
            System.out.printf("\u001B[32m[OK %s] Pedido: %s | Paso %d -> %d (%s) | Hilo: %s | Latencia: %dms\u001B[0m%n",
                    hora, evento.getPedidoId(), pasoAnterior, evento.getNumeroPaso(), evento.getNuevoEstado(), hilo, latenciaMs);
        }
    }
}