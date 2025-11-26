public class Biblioteca {
    private String nombre;
    private ListaEnlazadaSimple libros;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.libros = new ListaEnlazadaSimple();
    }

    public String getNombre() {
        return nombre;
    }

    public ListaEnlazadaSimple getLibros() {
        return libros;
    }

    public boolean agregarLibros(Libro libro) {
        if (libro == null) return false;
        libros.agregar(libro);
        return true;
    }

    public boolean eliminarLibro(Libro libro) {
        if (libro == null) return false;
        return libros.eliminar(libro);
    }

    public Libro findBookByIsbn(String isbn) {
        for (int i = 0; i < libros.size(); i++) {
            Libro l = (Libro) libros.get(i);
            if (l.getIsbn().equals(isbn)) {
                return l;
            }
        }
        return null;
    }

    public ListaEnlazadaSimple findBooksByTitle(String titulo) {
        ListaEnlazadaSimple found = new ListaEnlazadaSimple();
        for (int i = 0; i < libros.size(); i++) {
            Libro l = (Libro) libros.get(i);
            if (l.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                found.agregar(l);
            }
        }
        return found;
    }

    public ListaEnlazadaSimple findBooksByAuthor(String authorName) {
        ListaEnlazadaSimple found = new ListaEnlazadaSimple();
        for (int i = 0; i < libros.size(); i++) {
            Libro l = (Libro) libros.get(i);
            if (l.getAutor().equalsIgnoreCase(authorName)) {
                found.agregar(l);
            }
        }
        return found;
    }

    public ListaEnlazadaSimple getAvailableBooks() {
        ListaEnlazadaSimple available = new ListaEnlazadaSimple();
        for (int i = 0; i < libros.size(); i++) {
            Libro l = (Libro) libros.get(i);
            if (l.disponible()) {
                available.agregar(l);
            }
        }
        return available;
    }

    public ListaEnlazadaSimple getLoanedBooks() {
        ListaEnlazadaSimple loaned = new ListaEnlazadaSimple();
        for (int i = 0; i < libros.size(); i++) {
            Libro l = (Libro) libros.get(i);
            if (!l.disponible()) {
                loaned.agregar(l);
            }
        }
        return loaned;
    }

    public String getStatistics() {
        int totalBooks = libros.size();
        int availableBooks = getAvailableBooks().size();
        int loanedBooks = getLoanedBooks().size();

        return String.format(
            "Estadísticas de la Biblioteca:\n" +
            "- Total de Libros: %d\n" +
            "- Libros Disponibles: %d\n" +
            "- Libros Prestados: %d\n",
            totalBooks, availableBooks, loanedBooks
        );
    }

    @Override
    public String toString() {
        return "Biblioteca: " + nombre + " (Libros: " + libros.size() + ")";
    }
}
