package com.example.hexagonal.domain.port.in;

import com.example.hexagonal.domain.model.Producto;

/**
 * Puerto de entrada (driving port): caso de uso para crear un producto.
 * Define QUÉ hace el sistema, sin saber CÓMO.
 */
public interface CrearProductoUseCase {
    Producto crearProducto(Producto producto);
}
