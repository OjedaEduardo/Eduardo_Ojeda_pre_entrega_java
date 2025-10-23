package proyecto;

import java.util.ArrayList;

public class CrudLibros extends CrudConsola<Libro> {

    private final ArrayList<Libro> Libros;
    private final ArrayList<Genero> Genero;

    public CrudLibros(ArrayList<Libro> Libros, ArrayList<Genero> Genero) {
        this.Libros = Libros;
        this.Genero = Genero;
    }

    @Override
    public void crear() {
        System.out.println("1) Crear Libro");
        System.out.println("2) Crear Servicio");
        int op = leerEntero("Elegí una opción: ");

        if (op == 1) {
            String titulo = leerTexto("Titulo: ");
            double precio = leerDouble("Precio: ");
            if (Genero.isEmpty()) {
                System.out.println("No hay géneros. Creá uno primero.");
                return;
            }
            System.out.println("Géneros:");
            for (Genero c : Genero) {
                System.out.println(c.getId() + ") " + c.getNombre());
            }
            int idGen = leerEntero("Elegí id de género: ");
            Genero seleccionada = null;
            for (Genero c : Genero) {
                if (c.getId() == idGen) {
                    seleccionada = c;
                    break;
                }
            }
            if (seleccionada != null) {
                Libros.add(new Articulo(titulo, precio, seleccionada));
                System.out.println("Libro creado.");
            } else {
                System.out.println("Categoría inválida.");
            }
        } else if (op == 2) {
            String nombre = leerTexto("Nombre: ");
            double precio = leerDouble("Precio: ");
            int duracion = leerEntero("Duración (horas): ");
            Libros.add(new Servicio(nombre, precio, duracion));
            System.out.println("Servicio creado.");
        } else {
            System.out.println("Opción inválida.");
        }
    }

    @Override
    public void listar() {
        if (Libros.isEmpty()) {
            System.out.println("(sin libros)");
        } else {
            for (Libro p : Libros) {
                System.out.println(p);
            }
        }
    }

    @Override
    public void actualizar() {
        int id = leerEntero("Id del libro: ");
        for (Libro p : Libros) {
            if (p.getId() == id) {
                String nuevoTitulo = leerTexto("Nuevo título: ");
                double nuevoPrecio = leerDouble("Nuevo precio: ");
                p.setTitulo(nuevoTitulo);
                p.setPrecio(nuevoPrecio);

                if (p instanceof Articulo) {
                    System.out.println("¿Cambiar género? 1=Sí / 0=No");
                    int cam = leerEntero("Opción: ");
                    if (cam == 1) {
                        for (Genero c : Genero) {
                            System.out.println(c.getId() + ") " + c.getNombre());
                        }
                        int idGen = leerEntero("Elegí id de género: ");
                        for (Genero c : Genero) {
                            if (c.getId() == idGen) {
                                ((Articulo) p).setGenero(c);
                                break;
                            }
                        }
                    }
                }

                if (p instanceof Servicio) {
                    System.out.println("¿Cambiar duración (horas)? 1=Sí / 0=No");
                    int cam = leerEntero("Opción: ");
                    if (cam == 1) {
                        int dur = leerEntero("Nueva duración (horas): ");
                        ((Servicio) p).setDuracionHoras(dur);
                    }
                }

                System.out.println("Actualizado: " + p);
                return;
            }
        }
        System.out.println("No se encontró producto con id " + id);
    }

    @Override
    public void eliminar() {
        int id = leerEntero("Id del libro a eliminar: ");
        boolean eliminado = Libros.removeIf(p -> p.getId() == id);
        System.out.println(eliminado ? "Libro eliminado." : "No existía ese id.");
    }
}