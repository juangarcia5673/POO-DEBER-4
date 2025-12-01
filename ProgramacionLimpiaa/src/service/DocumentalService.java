package service;

import java.util.List;
import java.util.stream.Collectors;
import domain.Documental;
import repository.DocumentalRepository;

public class DocumentalService {
    private DocumentalRepository repo;

    public DocumentalService(DocumentalRepository repo) {
        this.repo = repo;
    }

    public List<Documental> buscarPorTema(String tema) {
        return repo.findAll().stream()
                .filter(d -> d.getTema().equalsIgnoreCase(tema))
                .collect(Collectors.toList());
    }
}