import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();

        biblioteca.agregarLibro(new Libro(1, "Java Básico"));
        biblioteca.agregarLibro(new Libro(2, "POO"));
        biblioteca.agregarLibro(new Libro(3, "Estructuras de Datos"));

        int opcion;

        do {
            System.out.println("\n===== SISTEMA DE BIBLIOTECA =====");
            System.out.println("1. Consultar libros");
            System.out.println("2. Prestar libro");
            System.out.println("3. Devolver libro");
            System.out.println("4. Verificar inventario");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    biblioteca.consultarLibros();
                    break;

                case 2:
                    System.out.print("Ingrese ID del libro: ");
                    int idPrestamo = sc.nextInt();
                    biblioteca.prestarLibro(idPrestamo);
                    break;

                case 3:
                    System.out.print("Ingrese ID del libro: ");
                    int idDevolucion = sc.nextInt();

                    System.out.print("Ingrese fecha límite (AAAA-MM-DD): ");
                    String fechaTexto = sc.next();

                    LocalDate fechaLimite =
                            LocalDate.parse(fechaTexto);

                    biblioteca.devolverLibro(
                            idDevolucion,
                            fechaLimite
                    );
                    break;

                case 4:
                    biblioteca.verificarInventario();
                    break;

                case 5:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 5);

    }
}
