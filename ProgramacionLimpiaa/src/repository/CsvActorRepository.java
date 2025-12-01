
package repository;

import java.io.IOException;
import java.util.*;
import domain.Actor;

public class CsvActorRepository implements ActorRepository {
    private String path;

    public CsvActorRepository(String path) {
        this.path = path;
    }

    @Override
    public List<Actor> findAll() {
        List<Actor> actores = new ArrayList<>();
        try {
            List<String[]> rows = CsvUtils.read(path);
            for (String[] r : rows) {
                String id = r[0];
                String nombre = r[1];
                String fechaNacimiento = r[2];
                actores.add(new Actor(id, nombre, fechaNacimiento));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return actores;
    }

    @Override
    public Optional<Actor> findById(String id) {
        return findAll().stream().filter(a -> a.getId().equals(id)).findFirst();
    }
}