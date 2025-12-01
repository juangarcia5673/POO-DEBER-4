
package repository;

import java.io.IOException;
import java.util.*;
import domain.SerieTV;
import domain.Temporada;

public class CsvSerieRepository implements SerieRepository {
    private String path;

    public CsvSerieRepository(String path) {
        this.path = path;
    }

    @Override
    public List<SerieTV> findAll() {
        List<SerieTV> series = new ArrayList<>();
        try {
            List<String[]> rows = CsvUtils.read(path);
            for (String[] r : rows) {
                String id = r[0];
                String titulo = r[1];
                int anio = Integer.parseInt(r[2]);
                int duracion = Integer.parseInt(r[3]);
                String genero = r[4];
                String showrunner = r[5];
                List<Temporada> temporadas = new ArrayList<>();
                if (r.length > 6) {
                    String[] tempData = r[6].split("\\|");
                    for (String t : tempData) {
                        String[] parts = t.split(":");
                        int numero = Integer.parseInt(parts[0]);
                        int episodios = Integer.parseInt(parts[1]);
                        temporadas.add(new Temporada(numero, episodios));
                    }
                }
                series.add(new SerieTV(id, titulo, anio, duracion, genero, showrunner, temporadas));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return series;
    }

    @Override
    public void saveAll(List<SerieTV> series) {
        List<String[]> rows = new ArrayList<>();
        rows.add(new String[]{"id","titulo","anio","duracion","genero","showrunner","temporadas"});
        for (SerieTV s : series) {
            StringBuilder tempBuilder = new StringBuilder();
            for (Temporada t : s.getTemporadas()) {
                tempBuilder.append(t.getNumero()).append(":").append(t.getEpisodios()).append("|");
            }
            rows.add(new String[]{
                s.getId(), s.getTitulo(), String.valueOf(s.getAnio()),
                String.valueOf(s.getDuracion()), s.getGenero(), s.getShowrunner(),
                tempBuilder.toString()
            });
        }
        try {
            CsvUtils.write(path, rows);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}