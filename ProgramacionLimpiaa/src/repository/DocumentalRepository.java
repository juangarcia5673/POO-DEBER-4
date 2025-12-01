
package repository;

import java.util.List;
import domain.Documental;

public interface DocumentalRepository {
    List<Documental> findAll();
    void saveAll(List<Documental> documentales);
}