package com.obsidian.ecommerce.service;

import com.obsidian.ecommerce.dto.ProductoRequestDTO;
import com.obsidian.ecommerce.exception.ResourceNotFoundException;
import com.obsidian.ecommerce.model.Categoria;
import com.obsidian.ecommerce.model.Producto;
import com.obsidian.ecommerce.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaService categoriaService;

    public ProductoService(ProductoRepository productoRepository, CategoriaService categoriaService) {
        this.productoRepository = productoRepository;
        this.categoriaService = categoriaService;
    }

    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    public Producto obtenerPorId(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con ID: " + id));
    }

    public List<Producto> buscarPorCategoria(Long categoriaId) {
        categoriaService.obtenerPorId(categoriaId);
        return productoRepository.findByCategoriaId(categoriaId);
    }

    public List<Producto> buscarPorNombre(String nombre) {
        return productoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    public List<Producto> buscarPorPrecioMaximo(double precioMaximo) {
        return productoRepository.findByPrecioLessThanEqual(precioMaximo);
    }

    public Producto crear(ProductoRequestDTO dto) {
        Categoria categoria = categoriaService.obtenerPorId(dto.getCategoriaId());

        Producto producto = new Producto(
                dto.getNombre().trim(),
                dto.getDescripcion(),
                dto.getPrecio(),
                dto.getStock(),
                dto.getImagenUrl(),
                categoria
        );
        return productoRepository.save(producto);
    }

    public Producto actualizar(Long id, ProductoRequestDTO dto) {
        Producto existente = obtenerPorId(id);
        Categoria categoria = categoriaService.obtenerPorId(dto.getCategoriaId());

        existente.setNombre(dto.getNombre().trim());
        existente.setDescripcion(dto.getDescripcion());
        existente.setPrecio(dto.getPrecio());
        existente.setStock(dto.getStock());
        existente.setImagenUrl(dto.getImagenUrl());
        existente.setCategoria(categoria);

        return productoRepository.save(existente);
    }

    public void eliminar(Long id) {
        Producto existente = obtenerPorId(id);
        productoRepository.delete(existente);
    }
}
