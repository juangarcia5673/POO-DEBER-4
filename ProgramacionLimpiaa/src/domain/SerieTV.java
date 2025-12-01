// SerieTV.java
package domain;

import java.util.List;

public class SerieTV extends ContenidoAudiovisual {
    private String showrunner;
    private List<Temporada> temporadas;

    public SerieTV(String id, String titulo, int anio, int duracion, String genero,
                   String showrunner, List<Temporada> temporadas) {
        super(id, titulo, anio, duracion, genero);
        this.showrunner = showrunner;
        this.temporadas = temporadas;
    }

    public String getShowrunner() { return showrunner; }
    public List<Temporada> getTemporadas() { return temporadas; }

    @Override
    public String toString() {
        return super.toString() + " - Showrunner: " + showrunner;
    }
}