package com.levelup.backend.repository.productos;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.levelup.backend.model.Producto;

public interface ProductoRepository extends MongoRepository<Producto, String> {
    List<Producto> findByStockLessThanEqual(Integer limite);
}
