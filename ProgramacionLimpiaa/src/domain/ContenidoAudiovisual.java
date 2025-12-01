package domain;

public abstract class ContenidoAudiovisual {
    private String id;
    private String titulo;
    private int anio;
    private int duracion;
    private String genero;

    // Constructor
    public ContenidoAudiovisual(String id, String titulo, int anio, int duracion, String genero) {
        this.id = id;
        this.titulo = titulo;
        this.anio = anio;
        this.duracion = duracion;
        this.genero = genero;
    }

    // Getters
    public String getId() { return id; }
    public String getTitulo() { return titulo; }
    public int getAnio() { return anio; }
    public int getDuracion() { return duracion; }
    public String getGenero() { return genero; }

    // toString para mostrar información
    @Override
    public String toString() {
        return titulo + " (" + anio + ")";
    }
}