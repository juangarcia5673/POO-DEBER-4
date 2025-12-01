package test;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import domain.Pelicula;
import service.PeliculaService;
import repository.PeliculaRepository;

class InMemoryPeliculaRepo implements PeliculaRepository {
    private List<Pelicula> data;
    InMemoryPeliculaRepo(List<Pelicula> data) { this.data = data; }
    public List<Pelicula> findAll() { return data; }
    public void saveAll(List<Pelicula> peliculas) { this.data = peliculas; }
}

public class PeliculaServiceTest {
    @Test
    void buscarPorGenero_devuelveCoincidencias() {
        Pelicula p1 = new Pelicula("P1","Matrix",1999,136,"Accion","Wachowski", List.of());
        Pelicula p2 = new Pelicula("P2","Titanic",1997,195,"Drama","Cameron", List.of());
        PeliculaService service = new PeliculaService(new InMemoryPeliculaRepo(List.of(p1,p2)));

        List<Pelicula> res = service.buscarPorGenero("Accion");
        assertEquals(1, res.size());
        assertEquals("Matrix", res.get(0).getTitulo());
    }
}