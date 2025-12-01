
package domain;

public class Actor {
    private String id;
    private String nombre;
    private String fechaNacimiento;

    public Actor(String id, String nombre, String fechaNacimiento) {
        this.id = id;
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getFechaNacimiento() { return fechaNacimiento; }
}