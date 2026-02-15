package com.example.demo.dtos;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;

public class PrestamoDTO {
	
	@NotNull(message = "El id del usuario es obligatorio")
    private Integer usuarioId;

    @NotNull(message = "El id del libro es obligatorio")
    private Integer libroId;

    private LocalDateTime fechaPrestamo;

    private LocalDateTime fechaDevolucion;

    private Boolean devuelto = false;

    // Getters y setters
    public Integer getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Integer usuarioId) { this.usuarioId = usuarioId; }

    public Integer getLibroId() { return libroId; }
    public void setLibroId(Integer libroId) { this.libroId = libroId; }

    public LocalDateTime getFechaPrestamo() { return fechaPrestamo; }
    public void setFechaPrestamo(LocalDateTime fechaPrestamo) { this.fechaPrestamo = fechaPrestamo; }

    public LocalDateTime getFechaDevolucion() { return fechaDevolucion; }
    public void setFechaDevolucion(LocalDateTime fechaDevolucion) { this.fechaDevolucion = fechaDevolucion; }

    public Boolean getDevuelto() { return devuelto; }
    public void setDevuelto(Boolean devuelto) { this.devuelto = devuelto; }
	
}
