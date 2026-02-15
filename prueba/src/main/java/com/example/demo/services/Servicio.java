package com.example.demo.services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dtos.LibroDTO;
import com.example.demo.dtos.PrestamoDTO;
import com.example.demo.dtos.UsuarioDTO;
import com.example.demo.entities.Libro;
import com.example.demo.entities.Prestamo;
import com.example.demo.entities.Usuario;
import com.example.demo.repositories.LibroRepository;
import com.example.demo.repositories.PrestamoRepository;
import com.example.demo.repositories.UsuarioRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class Servicio {
	
	@Autowired
	private UsuarioRepository usuarioRepo;
   
	@Autowired
	private LibroRepository libroRepo;
	
	@Autowired
    private PrestamoRepository prestamoRepo;

	// ==============================
    // Usuarios
    // ==============================
    public Usuario crearUsuario(UsuarioDTO dto) {
        Usuario u = new Usuario();
        u.setNombre(dto.getNombre());
        u.setEmail(dto.getEmail());
        u.setPassword(dto.getPassword());
        return usuarioRepo.save(u);
    }

    public List<Usuario> listarUsuarios() {
        return usuarioRepo.findAll();
    }

    public Optional<Usuario> obtenerUsuario(Integer id) {
        return usuarioRepo.findById(id);
    }

    // ==============================
    // Libros
    // ==============================
    public Libro crearLibro(LibroDTO dto) {
        Libro l = new Libro();
        l.setTitulo(dto.getTitulo());
        l.setAutor(dto.getAutor());
        l.setIsbn(dto.getIsbn());
        l.setFechaPublicacion(dto.getFechaPublicacion());
        l.setCantidad(dto.getCantidad());
        return libroRepo.save(l);
    }

    public List<Libro> listarLibros() {
        return libroRepo.findAll();
    }

    public Optional<Libro> obtenerLibro(Integer id) {
        return libroRepo.findById(id);
    }

    // ==============================
    // Prestamos
    // ==============================
    public Prestamo crearPrestamo(PrestamoDTO dto) {
        Prestamo p = new Prestamo();
        p.setUsuario(usuarioRepo.findById(dto.getUsuarioId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado")));
        p.setLibro(libroRepo.findById(dto.getLibroId())
                .orElseThrow(() -> new RuntimeException("Libro no encontrado")));
        p.setFechaPrestamo(dto.getFechaPrestamo() != null ? dto.getFechaPrestamo() : LocalDateTime.now());
        p.setFechaDevolucion(dto.getFechaDevolucion());
        p.setDevuelto(dto.getDevuelto() != null ? dto.getDevuelto() : false);
        return prestamoRepo.save(p);
    }

    public List<Prestamo> listarPrestamos() {
        return prestamoRepo.findAll();
    }

    public Optional<Prestamo> obtenerPrestamo(Integer id) {
        return prestamoRepo.findById(id);
    }
}
