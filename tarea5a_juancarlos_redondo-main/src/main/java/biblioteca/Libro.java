package biblioteca;

public class Libro {
    private String titulo;
    private String autor;
    private int anoPublicacion;
    private final String isbn;
    private Genero genero;
    private boolean disponible;
    
    // Constructor parametrizado con validación de isbn
    public Libro(String titulo, String autor, int anoPublicacion, String isbn, Genero genero, boolean disponible) {
        if (isbn == null || isbn.length() != 13 || !isbn.matches("\\d{13}")) {
            throw new IllegalArgumentException("El isbn debe contener exactamente 13 dígitos");
        }
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacion = anoPublicacion;
        this.isbn = isbn;
        this.genero = genero;
        this.disponible = disponible;
    }
    
    // Constructor por defecto
    public Libro() {
        this.titulo = "Sin título";
        this.autor = "Autor desconocido";
        this.anoPublicacion = 2026;
        this.isbn = "0000000000000";
        this.genero = Genero.NOVELA;
        this.disponible = true;
    }
    
    // Getters
    public String getTitulo() {
        return titulo;
    }
    
    public String getAutor() {
        return autor;
    }
    
    public int getAnoPublicacion() {
        return anoPublicacion;
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public Genero getGenero() {
        return genero;
    }
    
    public boolean isDisponible() {
        return disponible;
    }
    
    // Setters
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    public void setAutor(String autor) {
        this.autor = autor;
    }
    
    public void setAnoPublicacion(int anoPublicacion) {
        this.anoPublicacion = anoPublicacion;
    }
    
    public void setGenero(Genero genero) {
        this.genero = genero;
    }
    
    // Métodos de préstamo
    public void prestar() {
        if (disponible) {
            disponible = false;
        }
    }
    
    public void devolver() {
        if (!disponible) {
            disponible = true;
        }
    }
    
    // equals() y hashCode() usando isbn
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Libro libro = (Libro) obj;
        return isbn.equals(libro.isbn);
    }
    
    @Override
    public int hashCode() {
        return isbn.hashCode();
    }
    
    // toString()
    @Override
    public String toString() {
        return "Libro{" +
                "titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", anoPublicacion=" + anoPublicacion +
                ", isbn='" + isbn + '\'' +
                ", genero=" + genero +
                ", disponible=" + disponible +
                '}';
    }
}
