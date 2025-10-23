package proyecto;

public class Articulo extends Libro {

    private Genero genero;

    public Articulo(String titulo, double precio, Genero genero) {
        super(titulo, precio);
        this.genero = genero;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    @Override
    public double calcularDescuento() {
        return getPrecio() * 0.90; // 10% de descuento
    }

    @Override
    public String toString() {
        return super.toString() + ", género = " + (genero != null ? genero.getNombre() : "Sin género");
    }
}
