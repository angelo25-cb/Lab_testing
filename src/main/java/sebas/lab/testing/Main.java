package sebas.lab.testing;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        GestionBiblioteca libreria = new GestionBiblioteca();

        System.out.println("=== SISTEMA DE BIBLIOTECA EN EJECUCIÓN ===\n");

        // 1. Agregar libros
        Libro l1 = new Libro("Cien Años de Soledad", 45.0);
        Libro l2 = new Libro("1984", 30.0);
        Libro l3 = new Libro("El Principito", 20.0);

        System.out.println("Agregando libros:");
        System.out.println("* " + (libreria.agregarLibro(l1) ? "OK" : "Falló"));
        System.out.println("* " + (libreria.agregarLibro(l2) ? "OK" : "Falló"));
        System.out.println("* " + (libreria.agregarLibro(l3) ? "OK" : "Falló"));
        System.out.println();

        // 2. Precios con descuento
        System.out.println("Precios con descuento:");
        System.out.println("S/ 45.0 con 50% = " + libreria.calcularPrecioConDescuento(45.0, 50));
        System.out.println("S/ 30.0 con 100% = " + libreria.calcularPrecioConDescuento(30.0, 100));
        System.out.println();

        // 3. Disponibilidad
        System.out.println("Disponibilidad:");
        System.out.println("* '1984': " + libreria.estaDisponible("1984"));
        System.out.println("* 'Dune': " + libreria.estaDisponible("Dune"));
        System.out.println();

        // 4. Lista de disponibles
        System.out.println("Libros disponibles:");
        List<Libro> lista = libreria.obtenerLibrosDisponibles();
        for (Libro libro : lista) {
            System.out.println("  *" + libro);
        }
        System.out.println();

        // 5. Categoría del lector
        for (int i = 0; i < 15; i++) libreria.registrarLibroLeido();
        System.out.println("Categoría del lector (15 libros): " + libreria.obtenerCategoriaLector());

        System.out.println("\n=== ¡TODO FUNCIONA CORRECTAMENTE! ===");
    }
} 