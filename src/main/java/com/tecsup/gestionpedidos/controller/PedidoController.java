package com.tecsup.gestionpedidos.controller;

import com.tecsup.gestionpedidos.entity.Cliente;
import com.tecsup.gestionpedidos.entity.Pedido;
import com.tecsup.gestionpedidos.exception.ResourceNotFoundException;
import com.tecsup.gestionpedidos.repository.ClienteRepository;
import com.tecsup.gestionpedidos.repository.PedidoRepository;
import com.tecsup.gestionpedidos.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final PedidoService pedidoService;

    @GetMapping
    public List<Pedido> listar() {

        return pedidoRepository.findAll();
    }

    @GetMapping("/{id}")
    public Pedido buscar(@PathVariable Long id) {

        return pedidoRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado"));
    }

    @PostMapping
    public Pedido registrar(@RequestBody Pedido pedido) {

        Cliente cliente = clienteRepository.findById(pedido.getCliente().getId()).orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));

        pedido.setCliente(cliente);

        return pedidoService.registrarPedido(pedido);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {

        Pedido pedido = pedidoRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado"));

        pedidoRepository.delete(pedido);
    }
}
