
package repository;

import java.util.List;
import domain.SerieTV;

public interface SerieRepository {
    List<SerieTV> findAll();
    void saveAll(List<SerieTV> series);
}