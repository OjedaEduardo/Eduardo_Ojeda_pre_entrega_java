package proyecto;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        final ArrayList<Libro> Libros = new ArrayList<>();
        final ArrayList<Genero> Genero = new ArrayList<>();

        Genero.add(new Genero("Infantil"));
        Genero.add(new Genero("Terror"));
        Genero.add(new Genero("Ciencia Ficción"));
        Genero.add(new Genero("Romance"));

        final CrudLibros crudLib = new CrudLibros(Libros, Genero);
        final CrudGeneros crudGener = new CrudGeneros(Genero);

        int opcion;
        do {
            System.out.println("\n=== Menú Principal ===");
            System.out.println("1) CRUD de Libros");
            System.out.println("2) CRUD de Géneros");
            System.out.println("0) Salir");
            System.out.print("Opción: ");
            String linea = crudLib.scanner.nextLine();

            try {
                opcion = Integer.parseInt(linea.trim());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1 -> {
                    int op;
                    do {
                        crudLib.mostrarOpciones();
                        op = crudLib.leerEntero("");
                        switch (op) {
                            case 1 -> crudLib.crear();
                            case 2 -> crudLib.listar();
                            case 3 -> crudLib.actualizar();
                            case 4 -> crudLib.eliminar();
                            case 0 -> System.out.println("Volviendo al menú principal...");
                            default -> System.out.println("Opción inválida");
                        }
                    } while (op != 0);
                }
                case 2 -> {
                    int op;
                    do {
                        crudGener.mostrarOpciones();
                        op = crudGener.leerEntero("");
                        switch (op) {
                            case 1 -> crudGener.crear();
                            case 2 -> crudGener.listar();
                            case 3 -> crudGener.actualizar();
                            case 4 -> crudGener.eliminar();
                            case 0 -> System.out.println("Volviendo al menú principal...");
                            default -> System.out.println("Opción inválida");
                        }
                    } while (op != 0);
                }
                case 0 -> System.out.println("¡Hasta luego!");
                default -> System.out.println("Opción inválida");
            }
        } while (opcion != 0);
    }
}
