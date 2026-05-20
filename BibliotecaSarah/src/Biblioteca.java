import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private List<Libro> libros;

    public Biblioteca() {
        libros = new ArrayList<>();
    }

    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }


    public void consultarLibros() {
        System.out.println("\n---- INVENTARIO ----");

        for (Libro libro : libros) {
            System.out.println(
                    libro.getId() + " - " +
                            libro.getTitulo() +
                            " | Disponible: " +
                            libro.getDisponibilidad()
            );
        }
    }

    public Libro consultarLibro(int id) {
        for (Libro libro : libros) {
            if (libro.getId() == id) {
                return libro;
            }
        }
        return null;
    }

    public void prestarLibro(int id) {
        Libro libro = consultarLibro(id);

        if (libro != null) {
            libro.prestar();
        } else {
            System.out.println("Libro no encontrado.");
        }
    }

    public void devolverLibro(int id, LocalDate fechaLimite) {
        Libro libro = consultarLibro(id);

        if (libro != null) {
            libro.setDisponibilidad(true);
            System.out.println("Libro devuelto correctamente.");

            if (fechaLimite.isBefore(LocalDate.now())) {
                System.out.println("Multa por retraso.");
            }

        } else {
            System.out.println("Libro no encontrado.");
        }
    }

    public void verificarInventario() {
        consultarLibros();
    }
}