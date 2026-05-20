public class Libro {
    private int id;
    private String titulo;
    private boolean disponible;

    public Libro(int id, String titulo) {
        this.id = id;
        this.titulo = titulo;
        this.disponible = true;
    }

    public int getId() {
        return id;
    }
    public String getTitulo() {
        return titulo;
    }
    public boolean getDisponibilidad() {
        return disponible;
    }

    public void prestar() {
        if (disponible) {
            disponible = false;
            System.out.println("Libro prestado correctamente.");
        } else {
            System.out.println("El libro no está disponible.");
        }
    }

    public void setDisponibilidad(boolean disponible) {
        this.disponible = disponible;
    }
}