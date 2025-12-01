package test;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import domain.SerieTV;
import service.SerieService;
import repository.SerieRepository;

class InMemorySerieRepo implements SerieRepository {
    private List<SerieTV> data;
    InMemorySerieRepo(List<SerieTV> data) { this.data = data; }
    public List<SerieTV> findAll() { return data; }
    public void saveAll(List<SerieTV> series) { this.data = series; }
}

public class SerieServiceTest {
    @Test
    void buscarPorShowrunner_devuelveCoincidencias() {
        SerieTV s1 = new SerieTV("S1","Breaking Bad",2008,47,"Drama","Vince Gilligan", List.of());
        SerieTV s2 = new SerieTV("S2","Dark",2017,50,"SciFi","Baran bo Odar", List.of());
        SerieService service = new SerieService(new InMemorySerieRepo(List.of(s1,s2)));

        List<SerieTV> res = service.buscarPorShowrunner("Vince Gilligan");
        assertEquals(1, res.size());
        assertEquals("Breaking Bad", res.get(0).getTitulo());
    }
}