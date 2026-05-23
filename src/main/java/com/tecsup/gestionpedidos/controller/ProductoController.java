package com.tecsup.gestionpedidos.controller;

import com.tecsup.gestionpedidos.entity.Categoria;
import com.tecsup.gestionpedidos.entity.Producto;
import com.tecsup.gestionpedidos.exception.ResourceNotFoundException;
import com.tecsup.gestionpedidos.repository.CategoriaRepository;
import com.tecsup.gestionpedidos.repository.ProductoRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    @GetMapping
    public List<Producto> listar() {

        return productoRepository.findAll();
    }

    @GetMapping("/{id}")
    public Producto buscar(@PathVariable Long id) {

        return productoRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));
    }

    @PostMapping
    public Producto guardar(@Valid @RequestBody Producto producto) {

        Categoria categoria = categoriaRepository.findById(producto.getCategoria().getId()).orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada"));

        producto.setCategoria(categoria);

        return productoRepository.save(producto);
    }

    @PutMapping("/{id}")
    public Producto actualizar(@PathVariable Long id,
                               @Valid @RequestBody Producto producto) {

        Producto existente = productoRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));

        Categoria categoria = categoriaRepository.findById(producto.getCategoria().getId()).orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada"));

        existente.setNombre(producto.getNombre());
        existente.setDescripcion(producto.getDescripcion());
        existente.setPrecio(producto.getPrecio());
        existente.setStock(producto.getStock());
        existente.setCategoria(categoria);

        return productoRepository.save(existente);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {

        Producto producto = productoRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));

        productoRepository.delete(producto);
    }
}
