package principal;

import dao.LibroDAO;
import modelo.Libro;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        LibroDAO dao = new LibroDAO();

        int opcion;

        do {
            System.out.println("\n===== MiMundoLibro =====");
            System.out.println("1. Registrar libro");
            System.out.println("2. Listar libros");
            System.out.println("3. Actualizar libro");
            System.out.println("4. Eliminar libro");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Título: ");
                    String titulo = teclado.nextLine();

                    System.out.print("Descripción: ");
                    String descripcion = teclado.nextLine();

                    Libro nuevo = new Libro(titulo, descripcion);

                    if (dao.insertar(nuevo)) {
                        System.out.println("Libro registrado correctamente.");
                    } else {
                        System.out.println("No se pudo registrar el libro.");
                    }
                    break;

                case 2:
                    List<Libro> libros = dao.listar();

                    System.out.println("\n===== LISTA DE LIBROS =====");

                    for (Libro libro : libros) {
                        System.out.println("ID: " + libro.getIdLibro());
                        System.out.println("Título: " + libro.getTitulo());
                        System.out.println("Descripción: " + libro.getDescripcion());
                        System.out.println("-------------------------");
                    }

                    if (libros.isEmpty()) {
                        System.out.println("No hay libros registrados.");
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el ID del libro: ");
                    int idActualizar = teclado.nextInt();
                    teclado.nextLine();

                    System.out.print("Nuevo título: ");
                    String nuevoTitulo = teclado.nextLine();

                    System.out.print("Nueva descripción: ");
                    String nuevaDescripcion = teclado.nextLine();

                    Libro actualizado = new Libro(
                        idActualizar, nuevoTitulo, nuevaDescripcion
                    );

                    if (dao.actualizar(actualizado)) {
                        System.out.println("Libro actualizado correctamente.");
                    } else {
                        System.out.println("No se encontró el libro.");
                    }
                    break;

                case 4:
                    System.out.print("Ingrese el ID del libro que desea eliminar: ");
                    int idEliminar = teclado.nextInt();
                    teclado.nextLine();

                    System.out.print("¿Confirma la eliminación? (S/N): ");
                    String confirmacion = teclado.nextLine();

                    if (confirmacion.equalsIgnoreCase("S")) {
                        if (dao.eliminar(idEliminar)) {
                            System.out.println("Libro eliminado correctamente.");
                        } else {
                            System.out.println("No se encontró el libro.");
                        }
                    } else {
                        System.out.println("Eliminación cancelada.");
                    }
                    break;

                case 5:
                    System.out.println("Gracias por utilizar MiMundoLibro.");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 5);

        teclado.close();
    }
}


