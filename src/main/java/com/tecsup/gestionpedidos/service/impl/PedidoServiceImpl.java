package com.tecsup.gestionpedidos.service.impl;

import com.tecsup.gestionpedidos.entity.DetallePedido;
import com.tecsup.gestionpedidos.entity.Pedido;
import com.tecsup.gestionpedidos.entity.Producto;
import com.tecsup.gestionpedidos.exception.StockInsuficienteException;
import com.tecsup.gestionpedidos.repository.PedidoRepository;
import com.tecsup.gestionpedidos.repository.ProductoRepository;
import com.tecsup.gestionpedidos.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl  implements PedidoService {
    private final PedidoRepository pedidoRepository;
    private final ProductoRepository productoRepository;

    @Override
    public Pedido registrarPedido(Pedido pedido) {

        double total = 0;

        pedido.setFecha(LocalDate.now());

        for (DetallePedido detalle : pedido.getDetalles()) {

            Producto producto = productoRepository.findById(detalle.getProducto().getId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

            if (producto.getStock() < detalle.getCantidad()) {
                throw new StockInsuficienteException(
                        "Stock insuficiente para: " + producto.getNombre());
            }

            double subtotal = detalle.getCantidad() * producto.getPrecio();

            detalle.setSubtotal(subtotal);
            detalle.setPedido(pedido);

            detalle.setProducto(producto);

            total += subtotal;

            producto.setStock(producto.getStock() - detalle.getCantidad());
            productoRepository.save(producto);
        }

        pedido.setTotal(total);

        return pedidoRepository.save(pedido);
    }
}
