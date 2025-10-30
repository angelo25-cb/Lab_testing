package sebas.lab.testing;

public class Libro {
    private String titulo;
    private double precio;
    private boolean disponible;

    public Libro(String titulo, double precio) {
        this.titulo = titulo.trim();
        this.precio = precio;
        this.disponible = true;
    }

    public String getTitulo() { return titulo; }
    public double getPrecio() { return precio; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    @Override
    public String toString() {
        return titulo + " ($" + precio + ")";
    }
}