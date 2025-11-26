public class Main {
    public static void main(String[] args) {

        System.out.println("=== SISTEMA DE GESTIÓN DE BIBLIOTECA ===");
        System.out.println("Aplicación Java de consola iniciada.\n");
        
        // Crear una biblioteca
        Biblioteca biblioteca = new Biblioteca("Biblioteca Central");
        
        // Crear algunos libros
        Libro book1 = new Libro("El Quijote", "978-84-376-0494-7", "Miguel de Cervantes", 1605);
        Libro book2 = new Libro("Cien años de soledad", "978-84-376-0495-4", "Gabriel García Márquez", 1967);
        Libro book3 = new Libro("1984", "978-84-376-0496-1", "George Orwell", 1949);
        Libro book4 = new Libro("El amor en los tiempos del cólera", "978-84-376-0497-8", "Gabriel García Márquez", 1985);
        
        // Agregar libros a la biblioteca
        System.out.println("📚 AGREGANDO LIBROS:");
        biblioteca.agregarLibros(book1);
        biblioteca.agregarLibros(book2);
        biblioteca.agregarLibros(book3);
        biblioteca.agregarLibros(book4);
        System.out.println("✅ Libros agregados\n");
        
        // Buscar libros por título
        System.out.println("🔍 BÚSQUEDA POR TÍTULO ('amor'):");
        ListaEnlazadaSimple searchResults = biblioteca.findBooksByTitle("amor");
        
        for (int i = 0; i < searchResults.size(); i++) {
            System.out.println("  - " + searchResults.get(i));
        }

        // Buscar libros por autor
        System.out.println("\n🔍 BÚSQUEDA POR AUTOR ('García Márquez'):");
        ListaEnlazadaSimple authorBooks = biblioteca.findBooksByAuthor("García Márquez");
        
        for (int i = 0; i < authorBooks.size(); i++) {
            System.out.println("  - " + authorBooks.get(i));
        }
        
        // Simular préstamos
        System.out.println("\n📖 SIMULANDO PRÉSTAMOS:");

        Libro foundBook = biblioteca.findBookByIsbn("978-84-376-0494-7");
        if (foundBook != null && foundBook.lend()) {
            System.out.println("✅ Prestado: " + foundBook.getTitulo());
        }

        foundBook = biblioteca.findBookByIsbn("978-84-376-0495-4");
        if (foundBook != null && foundBook.lend()) {
            System.out.println("✅ Prestado: " + foundBook.getTitulo());
        }

        // Libros disponibles
        System.out.println("\n📚 LIBROS DISPONIBLES:");
        ListaEnlazadaSimple disponibles = biblioteca.getAvailableBooks();
        
        for (int i = 0; i < disponibles.size(); i++) {
            System.out.println("  - " + disponibles.get(i));
        }

        // Libros prestados
        System.out.println("\n📤 LIBROS PRESTADOS:");
        ListaEnlazadaSimple prestados = biblioteca.getLoanedBooks();
        
        for (int i = 0; i < prestados.size(); i++) {
            System.out.println("  - " + prestados.get(i));
        }

        // Mostrar estadísticas
        System.out.println("\n📊 ESTADÍSTICAS:");
        System.out.println(biblioteca.getStatistics());

        // Argumentos de línea de comando
        if (args.length > 0) {
            System.out.println("\n💻 ARGUMENTOS:");
            for (int i = 0; i < args.length; i++) {
                System.out.println("  " + args[i]);
            }
        }

        System.out.println("\n🎉 Demostración completada.");
    }
}

