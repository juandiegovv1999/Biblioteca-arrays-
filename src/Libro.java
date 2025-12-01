/**
 * Representa un libro dentro de la biblioteca.
 * Contiene la información básica del libro y su estado
 * de disponibilidad para préstamo.
 */
public class Libro {

    /**
     * Título del libro.
     */
    private final String titulo;

    /**
     * Autor del libro.
     */
    private String autor;

    /**
     * Indica si el libro está disponible para préstamo.
     */
    private boolean disponible;

    /**
     * Crea un libro con el título indicado y autor "desconocido".
     * El libro se marca como disponible por defecto.
     *
     * @param titulo título del libro
     * @throws IllegalArgumentException si el título es nulo o vacío
     */
    public Libro(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El titulo no puede ser nulo o vacio");
        }
        this.titulo = titulo;
        this.autor = "desconocido";
        this.disponible = true;
    }

    /**
     * Crea un libro con título y autor indicados.
     * El libro se marca como disponible por defecto.
     *
     * @param titulo título del libro
     * @param autor  autor del libro
     * @throws IllegalArgumentException si el título o el autor son nulos o vacíos
     */
    public Libro(String titulo, String autor) {
        this(titulo);
        if (autor == null || autor.isBlank()) {
            throw new IllegalArgumentException("El autor no puede ser nulo o vacio");
        }
        this.autor = autor;
    }

    /**
     * Obtiene el título del libro.
     *
     * @return título del libro
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * Obtiene el autor del libro.
     *
     * @return autor del libro
     */
    public String getAutor() {
        return autor;
    }

    /**
     * Indica si el libro está disponible para préstamo.
     *
     * @return {@code true} si está disponible, {@code false} si está prestado
     */
    public boolean isDisponible() {
        return disponible;
    }

    /**
     * Cambia el estado de disponibilidad del libro.
     *
     * @param disponible nuevo estado de disponibilidad
     */
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}
