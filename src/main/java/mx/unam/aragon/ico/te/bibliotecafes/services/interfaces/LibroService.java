package mx.unam.aragon.ico.te.bibliotecafes.services.interfaces;

import mx.unam.aragon.ico.te.bibliotecafes.entities.Libro;

import java.util.ArrayList;

public interface LibroService {

    Libro consultarLibro(Integer id);
    ArrayList<Libro> obtenerTodos();
    Libro agregarNuevoLibro(Libro libro);
    Libro actualizarLibroCompleto(Integer id, Libro libro);
    Libro actualizarLibroParcial(Integer id, Libro libro);
    Libro eliminarLibro(Integer id);

}
