
package repository;

import java.io.IOException;
import java.util.*;
import domain.Documental;
import domain.Investigador;

public class CsvDocumentalRepository implements DocumentalRepository {
    private String path;

    public CsvDocumentalRepository(String path) {
        this.path = path;
    }

    @Override
    public List<Documental> findAll() {
        List<Documental> documentales = new ArrayList<>();
        try {
            List<String[]> rows = CsvUtils.read(path);
            for (String[] r : rows) {
                String id = r[0];
                String titulo = r[1];
                int anio = Integer.parseInt(r[2]);
                int duracion = Integer.parseInt(r[3]);
                String genero = r[4];
                String tema = r[5];
                List<Investigador> investigadores = new ArrayList<>();
                documentales.add(new Documental(id, titulo, anio, duracion, genero, tema, investigadores));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return documentales;
    }

    @Override
    public void saveAll(List<Documental> documentales) {
        List<String[]> rows = new ArrayList<>();
        rows.add(new String[]{"id","titulo","anio","duracion","genero","tema","investigadores"});
        for (Documental d : documentales) {
            rows.add(new String[]{
                d.getId(), d.getTitulo(), String.valueOf(d.getAnio()),
                String.valueOf(d.getDuracion()), d.getGenero(), d.getTema(), ""
            });
        }
        try {
            CsvUtils.write(path, rows);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}