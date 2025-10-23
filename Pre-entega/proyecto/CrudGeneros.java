package proyecto;

import java.util.ArrayList;

public class CrudGeneros extends CrudConsola<Genero> {

    private final ArrayList<Genero> categorias;

    public CrudGeneros(ArrayList<Genero> categorias) {
        this.categorias = categorias;
    }

    @Override
    public void crear() {
        String nombre = leerTexto("Agregar nuevo género: ");
        categorias.add(new Genero(nombre));
        System.out.println("Género creado.");
    }

    @Override
    public void listar() {
        if (categorias.isEmpty()) {
            System.out.println("(sin géneros)");
        } else {
            for (Genero c : categorias) {
                System.out.println(c);
            }
        }
    }

    @Override
    public void actualizar() {
        int id = leerEntero("Id de la categoría: ");
        for (Genero c : categorias) {
            if (c.getId() == id) {
                String nuevo = leerTexto("Nuevo nombre: ");
                c.setNombre(nuevo);
                System.out.println("Actualizada: " + c);
                return;
            }
        }
        System.out.println("No se encontró género con id " + id);
    }

    @Override
    public void eliminar() {
        int id = leerEntero("Id del género a eliminar: ");
        boolean eliminado = categorias.removeIf(c -> c.getId() == id);
        System.out.println(eliminado ? "Género eliminado." : "No existía ese id.");
    }
}
