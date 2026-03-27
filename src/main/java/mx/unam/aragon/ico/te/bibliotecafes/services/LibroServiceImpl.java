package mx.unam.aragon.ico.te.bibliotecafes.services;

import mx.unam.aragon.ico.te.bibliotecafes.entities.Libro;
import mx.unam.aragon.ico.te.bibliotecafes.models.LibroException;
import mx.unam.aragon.ico.te.bibliotecafes.repositories.LibroRepository;
import mx.unam.aragon.ico.te.bibliotecafes.services.interfaces.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class LibroServiceImpl implements LibroService {
    @Autowired
    private LibroRepository libroRepository;

    @Override
    public Libro consultarLibro(Integer id) {
        return libroRepository.findById(id).orElse(null);
    }

    @Override
    public ArrayList<Libro> obtenerTodos() {
        ArrayList<Libro> libros = new ArrayList<>();
        libroRepository.findAll().forEach(libros::add);
        return libros;
    }

    @Override
    public Libro agregarNuevoLibro(Libro libro) {
        return libroRepository.save(libro);
    }

    @Override
    public Libro actualizarLibroCompleto(Integer id, Libro libro) {
        Optional<Libro> optional = libroRepository.findById(id);
        if (!optional.isPresent()) {
            throw new LibroException("Libro no encontrado con id: " + id);
        }
        Libro libroExistente = optional.get();
        libroExistente.setTitulo(libro.getTitulo());
        libroExistente.setAutor(libro.getAutor());
        libroExistente.setEditorial(libro.getEditorial());
        libroExistente.setCorreoElectronicoEditorial(libro.getCorreoElectronicoEditorial());
        libroExistente.setPrecio(libro.getPrecio());
        libroExistente.setGenero(libro.getGenero());
        return libroRepository.save(libroExistente);
    }

    @Override
    public Libro actualizarLibroParcial(Integer id, Libro libro) {
        Optional<Libro> optional = libroRepository.findById(id);
        if (!optional.isPresent()) {
            throw new LibroException("Libro no encontrado con id: " + id);
        }
        Libro libroExistente = optional.get();
        if (libro.getTitulo() != null && !libro.getTitulo().isEmpty()) {
            libroExistente.setTitulo(libro.getTitulo());
        }
        if (libro.getAutor() != null && !libro.getAutor().isEmpty()) {
            libroExistente.setAutor(libro.getAutor());
        }
        if (libro.getEditorial() != null && !libro.getEditorial().isEmpty()) {
            libroExistente.setEditorial(libro.getEditorial());
        }
        if (libro.getCorreoElectronicoEditorial() != null && !libro.getCorreoElectronicoEditorial().isEmpty()) {
            libroExistente.setCorreoElectronicoEditorial(libro.getCorreoElectronicoEditorial());
        }
        if (libro.getPrecio() > 0) {
            libroExistente.setPrecio(libro.getPrecio());
        }
        if (libro.getGenero() != null && !libro.getGenero().isEmpty()) {
            libroExistente.setGenero(libro.getGenero());
        }
        return libroRepository.save(libroExistente);
    }

    @Override
    public Libro eliminarLibro(Integer id) {
        Optional<Libro> optional = libroRepository.findById(id);
        if (!optional.isPresent()) {
            throw new LibroException("Libro no encontrado con id: " + id);
        }
        Libro libro = optional.get();
        libroRepository.delete(libro);
        return libro;
    }
}