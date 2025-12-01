
package domain;

import java.util.List;

public class Pelicula extends ContenidoAudiovisual {
    private String director;
    private List<Actor> actores;

    public Pelicula(String id, String titulo, int anio, int duracion, String genero,
                    String director, List<Actor> actores) {
        super(id, titulo, anio, duracion, genero);
        this.director = director;
        this.actores = actores;
    }

    public String getDirector() { return director; }
    public List<Actor> getActores() { return actores; }

    @Override
    public String toString() {
        return super.toString() + " - Dirigida por " + director;
    }
}