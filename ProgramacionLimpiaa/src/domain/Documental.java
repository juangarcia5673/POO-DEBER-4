
package domain;

import java.util.List;

public class Documental extends ContenidoAudiovisual {
    private String tema;
    private List<Investigador> investigadores;

    public Documental(String id, String titulo, int anio, int duracion, String genero,
                      String tema, List<Investigador> investigadores) {
        super(id, titulo, anio, duracion, genero);
        this.tema = tema;
        this.investigadores = investigadores;
    }

    public String getTema() { return tema; }
    public List<Investigador> getInvestigadores() { return investigadores; }

    @Override
    public String toString() {
        return super.toString() + " - Tema: " + tema;
    }
}