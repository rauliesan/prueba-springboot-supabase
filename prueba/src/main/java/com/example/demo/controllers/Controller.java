package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dtos.LibroDTO;
import com.example.demo.dtos.PrestamoDTO;
import com.example.demo.dtos.UsuarioDTO;
import com.example.demo.entities.Libro;
import com.example.demo.entities.Prestamo;
import com.example.demo.entities.Usuario;
import com.example.demo.services.Servicio;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class Controller {
	
	@Autowired
	private Servicio service;

	// ==============================
    // Usuarios
    // ==============================
    @PostMapping("/usuarios")
    public ResponseEntity<Usuario> crearUsuario(@Valid @RequestBody UsuarioDTO dto) {
        return ResponseEntity.ok(service.crearUsuario(dto));
    }

    @GetMapping("/usuarios")
    public List<Usuario> listarUsuarios() {
        return service.listarUsuarios();
    }

    @GetMapping("/usuarios/{id}")
    public ResponseEntity<Usuario> obtenerUsuario(@PathVariable Integer id) {
        return service.obtenerUsuario(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ==============================
    // Libros
    // ==============================
    @PostMapping("/libros")
    public ResponseEntity<Libro> crearLibro(@Valid @RequestBody LibroDTO dto) {
        return ResponseEntity.ok(service.crearLibro(dto));
    }

    @GetMapping("/libros")
    public List<Libro> listarLibros() {
        return service.listarLibros();
    }

    @GetMapping("/libros/{id}")
    public ResponseEntity<Libro> obtenerLibro(@PathVariable Integer id) {
        return service.obtenerLibro(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ==============================
    // Prestamos
    // ==============================
    @PostMapping("/prestamos")
    public ResponseEntity<Prestamo> crearPrestamo(@Valid @RequestBody PrestamoDTO dto) {
        return ResponseEntity.ok(service.crearPrestamo(dto));
    }

    @GetMapping("/prestamos")
    public List<Prestamo> listarPrestamos() {
        return service.listarPrestamos();
    }

    @GetMapping("/prestamos/{id}")
    public ResponseEntity<Prestamo> obtenerPrestamo(@PathVariable Integer id) {
        return service.obtenerPrestamo(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
	
}
