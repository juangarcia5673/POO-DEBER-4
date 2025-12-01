package service;

import java.util.List;
import java.util.stream.Collectors;
import domain.SerieTV;
import repository.SerieRepository;

public class SerieService {
    private SerieRepository repo;

    public SerieService(SerieRepository repo) {
        this.repo = repo;
    }

    public List<SerieTV> buscarPorShowrunner(String showrunner) {
        return repo.findAll().stream()
                .filter(s -> s.getShowrunner().equalsIgnoreCase(showrunner))
                .collect(Collectors.toList());
    }
}