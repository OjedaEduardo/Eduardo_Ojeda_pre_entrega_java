package proyecto;

public abstract class Libro implements Vendible {

    private int id;
    private String titulo;
    private double precio;

    private static int contador = 1;

    public Libro(String titulo, double precio) {
        this.id = contador++;
        this.titulo = titulo;
        this.precio = precio;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public abstract double calcularDescuento();

    @Override
    public String toString() { // Representación legible
        return "Producto: id = " + id + ", título = " + titulo + " , precio = " + precio + " ";
    }
}