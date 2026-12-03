package com.obsidian.ecommerce.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class PedidoRequestDTO {

    @NotNull(message = "El ID del usuario es obligatorio")
    private Long usuarioId;

    @NotEmpty(message = "El pedido debe contener al menos un producto")
    @Valid
    private List<ItemPedidoRequestDTO> itemsPedido;

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public List<ItemPedidoRequestDTO> getItemsPedido() { return itemsPedido; }
    public void setItemsPedido(List<ItemPedidoRequestDTO> itemsPedido) { this.itemsPedido = itemsPedido; }
}
