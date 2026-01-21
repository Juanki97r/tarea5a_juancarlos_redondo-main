package biblioteca;

public enum Genero {
    NOVELA("Novela"),
    FICCION("Ficcion"),
    POESIA("Poesia"),
    RELATO("Relato");
    
    private final String descripcion;
    
    Genero(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
}
