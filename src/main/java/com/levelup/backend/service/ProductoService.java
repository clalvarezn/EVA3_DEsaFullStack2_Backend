package com.levelup.backend.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.levelup.backend.model.Producto;
import com.levelup.backend.repository.productos.ProductoRepository;

@Service
public class ProductoService {

    private static final int LIMITE_STOCK_CRITICO = 3;
    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    public Producto obtenerPorId(String id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado: " + id));
    }

    public Producto crear(Producto producto) {
        producto.setId(null);
        return productoRepository.save(producto);
    }

    public Producto actualizar(String id, Producto datos) {
        Producto existente = obtenerPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setDescripcion(datos.getDescripcion());
        existente.setPrecio(datos.getPrecio());
        existente.setImagen(datos.getImagen());
        existente.setDetalle(datos.getDetalle());
        existente.setCategoria(datos.getCategoria());
        existente.setMarca(datos.getMarca());
        existente.setStock(datos.getStock());
        return productoRepository.save(existente);
    }

    public void eliminar(String id) {
        Producto existente = obtenerPorId(id);
        productoRepository.delete(existente);
    }

    public List<Producto> listarStockCritico() {
        return productoRepository.findByStockLessThanEqual(LIMITE_STOCK_CRITICO);
    }
}
