
package repository;

import java.io.IOException;
import java.util.*;
import domain.Pelicula;
import domain.Actor;

public class CsvPeliculaRepository implements PeliculaRepository {
    private String path;

    public CsvPeliculaRepository(String path) {
        this.path = path;
    }

    @Override
    public List<Pelicula> findAll() {
        List<Pelicula> peliculas = new ArrayList<>();
        try {
            List<String[]> rows = CsvUtils.read(path);
            for (String[] r : rows) {
                String id = r[0];
                String titulo = r[1];
                int anio = Integer.parseInt(r[2]);
                int duracion = Integer.parseInt(r[3]);
                String genero = r[4];
                String director = r[5];
                peliculas.add(new Pelicula(id, titulo, anio, duracion, genero, director, new ArrayList<Actor>()));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return peliculas;
    }

    @Override
    public void saveAll(List<Pelicula> peliculas) {
        List<String[]> rows = new ArrayList<>();
        rows.add(new String[]{"id","titulo","anio","duracion","genero","director"});
        for (Pelicula p : peliculas) {
            rows.add(new String[]{
                p.getId(), p.getTitulo(), String.valueOf(p.getAnio()),
                String.valueOf(p.getDuracion()), p.getGenero(), p.getDirector()
            });
        }
        try {
            CsvUtils.write(path, rows);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}