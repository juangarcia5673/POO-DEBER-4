package service;

import java.util.List;
import java.util.stream.Collectors;
import domain.Pelicula;
import repository.PeliculaRepository;

public class PeliculaService {
    private PeliculaRepository repo;

    public PeliculaService(PeliculaRepository repo) {
        this.repo = repo;
    }

    public List<Pelicula> buscarPorGenero(String genero) {
        return repo.findAll().stream()
                .filter(p -> p.getGenero().equalsIgnoreCase(genero))
                .collect(Collectors.toList());
    }

    public List<Pelicula> buscarPorDirector(String director) {
        return repo.findAll().stream()
                .filter(p -> p.getDirector().equalsIgnoreCase(director))
                .collect(Collectors.toList());
    }
}