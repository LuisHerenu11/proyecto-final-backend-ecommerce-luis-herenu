package com.obsidian.ecommerce.service;

import com.obsidian.ecommerce.dto.ItemPedidoRequestDTO;
import com.obsidian.ecommerce.dto.PedidoRequestDTO;
import com.obsidian.ecommerce.exception.ResourceNotFoundException;
import com.obsidian.ecommerce.exception.StockInsuficienteException;
import com.obsidian.ecommerce.model.LineaPedido;
import com.obsidian.ecommerce.model.Pedido;
import com.obsidian.ecommerce.model.Producto;
import com.obsidian.ecommerce.model.Usuario;
import com.obsidian.ecommerce.repository.PedidoRepository;
import com.obsidian.ecommerce.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ProductoRepository productoRepository;
    private final UsuarioService usuarioService;

    public PedidoService(
            PedidoRepository pedidoRepository,
            ProductoRepository productoRepository,
            UsuarioService usuarioService
    ) {
        this.pedidoRepository = pedidoRepository;
        this.productoRepository = productoRepository;
        this.usuarioService = usuarioService;
    }

    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    public Pedido obtenerPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado con ID: " + id));
    }

    public List<Pedido> listarPorUsuario(Long usuarioId) {
        usuarioService.obtenerPorId(usuarioId);
        return pedidoRepository.findByUsuarioId(usuarioId);
    }

    @Transactional
    public Pedido crearPedido(PedidoRequestDTO dto) {
        Usuario usuario = usuarioService.obtenerPorId(dto.getUsuarioId());

        Pedido pedido = new Pedido();
        pedido.setUsuario(usuario);

        for (ItemPedidoRequestDTO itemDto : dto.getItemsPedido()) {
            Producto producto = productoRepository.findById(itemDto.getProductoId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Producto no encontrado con ID: " + itemDto.getProductoId()));

            if (producto.getStock() < itemDto.getCantidad()) {
                throw new StockInsuficienteException(
                        "Stock insuficiente para '" + producto.getNombre()
                                + "'. Disponible: " + producto.getStock()
                                + ", solicitado: " + itemDto.getCantidad());
            }

            producto.descontarStock(itemDto.getCantidad());
            productoRepository.save(producto);

            LineaPedido linea = new LineaPedido(producto, itemDto.getCantidad());
            pedido.agregarLinea(linea);
        }

        pedido.calcularTotal();
        return pedidoRepository.save(pedido);
    }
}
