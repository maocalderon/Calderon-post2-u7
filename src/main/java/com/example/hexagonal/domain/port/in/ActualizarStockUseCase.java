package com.example.hexagonal.domain.port.in;

import com.example.hexagonal.domain.model.Producto;

/**
 * Puerto de entrada: caso de uso para reducir el stock de un producto.
 */
public interface ActualizarStockUseCase {
    Producto reducirStock(Long id, int cantidad);
}
