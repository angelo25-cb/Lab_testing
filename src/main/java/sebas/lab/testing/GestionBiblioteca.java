package sebas.lab.testing;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GestionBiblioteca {
    private Map<String, Libro> libros = new HashMap<>();
    private int librosLeidos = 0;

    public double calcularPrecioConDescuento(double precioOriginal, double porcentajeDescuento) {
        if (precioOriginal < 0) throw new IllegalArgumentException("Precio negativo");
        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) throw new IllegalArgumentException("Descuento inválido");
        return precioOriginal * (1 - porcentajeDescuento / 100);
    }

    public boolean estaDisponible(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) return false;
        return libros.get(titulo.trim()) != null;
    }

    public boolean agregarLibro(Libro libro) {
        if (libro == null || libro.getTitulo() == null || libro.getTitulo().trim().isEmpty()) return false;
        String titulo = libro.getTitulo().trim();
        if (libros.containsKey(titulo)) return false;
        libros.put(titulo, libro);
        return true;
    }

    public String obtenerCategoriaLector() {
        if (librosLeidos <= 0) return "Principiante";
        if (librosLeidos <= 10) return "Intermedio";
        if (librosLeidos <= 50) return "Avanzado";
        return "Experto";
    }

    public void registrarLibroLeido() {
        librosLeidos++;
    }

    public List<Libro> obtenerLibrosDisponibles() {
        List<Libro> disponibles = new ArrayList<>();
        for (Libro libro : libros.values()) {
            if (libro.isDisponible()) disponibles.add(libro);
        }
        return new ArrayList<>(disponibles);
    }
}