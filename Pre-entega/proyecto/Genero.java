package proyecto;

public class Genero {

    private int id;
    private String nombre;

    private static int contador = 1;

    public Genero(String nombre) {
        this.id = contador++;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return " Genero: " + nombre + "";
    }
}
