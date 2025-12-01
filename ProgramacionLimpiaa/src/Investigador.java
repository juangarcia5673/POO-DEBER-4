public class Investigador {
    private String id;
    private String nombre;
    private String campo;

    public Investigador(String id, String nombre, String campo) {
        this.id = id;
        this.nombre = nombre;
        this.campo = campo;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCampo() { return campo; }

    @Override
    public String toString() {
        return nombre + " - " + campo;
    }
}