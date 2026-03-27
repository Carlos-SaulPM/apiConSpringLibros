package mx.unam.aragon.ico.te.bibliotecafes.repositories;

import mx.unam.aragon.ico.te.bibliotecafes.entities.Libro;
import org.springframework.data.repository.CrudRepository;

public interface LibroRepository extends CrudRepository<Libro, Integer> {
}
