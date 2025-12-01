package test;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import domain.Documental;
import service.DocumentalService;
import repository.DocumentalRepository;

class InMemoryDocumentalRepo implements DocumentalRepository {
    private List<Documental> data;
    InMemoryDocumentalRepo(List<Documental> data) { this.data = data; }
    public List<Documental> findAll() { return data; }
    public void saveAll(List<Documental> documentales) { this.data = documentales; }
}

public class DocumentalServiceTest {
    @Test
    void buscarPorTema_devuelveCoincidencias() {
        Documental d1 = new Documental("D1","Planeta Tierra",2006,60,"Naturaleza","Ecosistemas", List.of());
        Documental d2 = new Documental("D2","Cosmos",2014,55,"Ciencia","Universo", List.of());
        DocumentalService service = new DocumentalService(new InMemoryDocumentalRepo(List.of(d1,d2)));

        List<Documental> res = service.buscarPorTema("Ecosistemas");
        assertEquals(1, res.size());
        assertEquals("Planeta Tierra", res.get(0).getTitulo());
    }
}