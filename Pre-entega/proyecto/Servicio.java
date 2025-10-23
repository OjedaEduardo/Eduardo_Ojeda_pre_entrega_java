package proyecto;

public class Servicio extends Libro {

    private int duracionHoras;

    public Servicio(String nombre, double precio, int duracionHoras) {
        super(nombre, precio);
        this.duracionHoras = duracionHoras;
    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(int duracionHoras) {
    }

    @Override
    public double calcularDescuento() {
        return getPrecio() * 0.80; // 20% de descuento
    }

    @Override
    public String toString() {
        return super.toString() + ", duracion = " + duracionHoras + "h";
    }
}