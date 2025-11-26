public class Libro {
    private String titulo;
    private String isbn;
    private String autor;
    private int anioPublicacion;
    private boolean disponible;
    private int timesLoaned;
    static int contador = 0;
    private Pila historialPrestamos = new Pila();

    
    /**
     * Constructor completo para crear un libro
     * @param title El título del libro
     * @param isbn El identificador único ISBN
     * @param author El autor del libro
     * @param publicationYear El año de publicación
     */
    public Libro (String titulo, String isbn, String autor, int anioPublicacion) {
        this.titulo = titulo;
        this.isbn = isbn;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        this.disponible = true;
        this.timesLoaned = 0;
    }
    
    // Getters
    public String getTitulo() {
        return titulo;
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public String getAutor() {
        return autor;
    }
    
    public int getAnioPublicacion() {
        return anioPublicacion;
    }
    
    public boolean disponible() {
        return disponible;
    }
    
    public int getTimesLoaned() {
        return timesLoaned;
    }
    
    // Setters
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    
    public void setAutor(String autor) {
        this.autor = autor;
    }
    
    public void setAnioPublicacion(int anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }
    
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    
    public void setTimesLoaned(int timesLoaned) {
        this.timesLoaned = timesLoaned;
    }
    
    /**
     * Presta el libro si está disponible
     * @return true si se pudo prestar, false si no estaba disponible
     */
    public boolean lend() {
        if (disponible) {
            disponible = false;
            timesLoaned++;
            return true;
        }
        return false;
    }
    
public void registrarPrestamo(String usuario, String fecha) {
    try {
        OperacionPrestamo op = new OperacionPrestamo(usuario, fecha);
        historialPrestamos.insertar(op);
    } catch (Exception e) {
        System.out.println("No se pudo registrar el préstamo: " + e.getMessage());
    }
}

public OperacionPrestamo verUltimoPrestamo() {
    try {
        return (OperacionPrestamo) historialPrestamos.cimaPila();
    } catch (Exception e) {
        return null;
    }
}

public OperacionPrestamo deshacerUltimoPrestamo() {
    try {
        return (OperacionPrestamo) historialPrestamos.quitar();
    } catch (Exception e) {
        return null;
    }
}



    /**
     * Devuelve el libro, marcándolo como disponible
     */
    public void returnBook() {
        disponible = true;
    }
    
    /**
     * Representación legible del libro
     * @return String con la información del libro
     */
    @Override
    public String toString() {
    return titulo + " - " + autor + " (" + anioPublicacion + ") ISBN: " + isbn;
}

    }


