
package repository;

import java.util.List;
import domain.Pelicula;

public interface PeliculaRepository {
    List<Pelicula> findAll();
    void saveAll(List<Pelicula> peliculas);
}