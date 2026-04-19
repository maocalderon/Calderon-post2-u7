package com.example.hexagonal.domain.model;

import com.example.hexagonal.domain.model.exception.PrecioInvalidoException;
import com.example.hexagonal.domain.model.exception.StockInsuficienteException;
import java.math.BigDecimal;

/**
 * Entidad de dominio pura: sin anotaciones JPA ni Spring.
 * Contiene únicamente lógica de negocio.
 */
public class Producto {

    private Long id;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private int stock;

    public Producto() {}

    public Producto(Long id, String nombre, String descripcion, BigDecimal precio, int stock) {
        this.id          = id;
        this.nombre      = nombre;
        this.descripcion = descripcion;
        this.precio      = precio;
        this.stock       = stock;
    }

    // ── Lógica de negocio pura ──────────────────────────────────────────────

    /**
     * Reduce el stock del producto. Lanza excepción si no hay suficiente.
     */
    public void reducirStock(int cantidad) {
        if (cantidad > this.stock) {
            throw new StockInsuficienteException(
                "Stock insuficiente. Disponible: " + this.stock);
        }
        this.stock -= cantidad;
    }

    /**
     * Indica si el producto tiene unidades disponibles.
     */
    public boolean estaDisponible() {
        return this.stock > 0;
    }

    /**
     * Valida que el precio sea mayor a cero.
     */
    public void validarPrecio() {
        if (this.precio == null || this.precio.compareTo(BigDecimal.ZERO) <= 0) {
            throw new PrecioInvalidoException("El precio debe ser mayor a cero.");
        }
    }

    // ── Getters y Setters ───────────────────────────────────────────────────

    public Long getId()                    { return id; }
    public void setId(Long id)             { this.id = id; }

    public String getNombre()              { return nombre; }
    public void setNombre(String nombre)   { this.nombre = nombre; }

    public String getDescripcion()                   { return descripcion; }
    public void setDescripcion(String descripcion)   { this.descripcion = descripcion; }

    public BigDecimal getPrecio()                    { return precio; }
    public void setPrecio(BigDecimal precio)         { this.precio = precio; }

    public int getStock()                  { return stock; }
    public void setStock(int stock)        { this.stock = stock; }
}
