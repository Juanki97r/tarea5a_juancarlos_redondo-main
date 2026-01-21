package biblioteca;
import java.util.ArrayList;


public class CatalogoLibros {
    
    private ArrayList<Libro> catalogo;

    public CatalogoLibros () {
       this.catalogo = new ArrayList<>(100);
}


public int cantidad(){
    return catalogo.size();
}
public boolean estaVacia(){
    return catalogo.isEmpty();
}
public Libro obtener(int pos){
    return catalogo.get(pos);

}
public void cambiar(int pos, Libro libroNuevo){
    catalogo.set(pos, libroNuevo);
}
public void guardar(Libro libroNuevo){
    catalogo.addLast(libroNuevo);
}
public void eliminar(int pos){
    catalogo.remove(pos);
}
public void eliminarPorIsbn(String isbn){
    
    for(int i =0; i<catalogo.size();i++){
        Libro libro = catalogo.get(i);
        if (libro.getIsbn().equals(isbn)) {
            catalogo.remove(i);
        }
    }
}
public void imprimir(){
    System.out.println(catalogo.toString());
}
public int buscar(Libro libro){
return catalogo.indexOf(libro);

}
public ArrayList<Libro> buscarAutor(String autor){
ArrayList<Libro> listaAutores = new ArrayList<>(catalogo.size());
Libro referencia; 
for(int i = 0; i<catalogo.size(); i++){
    referencia = catalogo.get(i);
    if(referencia.getAutor().equalsIgnoreCase(autor)){
        listaAutores.add(referencia);

    }
}
return listaAutores;


}

public Libro buscarIsbn(String isbn){
    Libro referencia;
    for(int i =0; i<catalogo.size(); i++){
        referencia=catalogo.get(i);

        if(referencia.getIsbn().equals(isbn)){
            return referencia;
        }
    }

    return null;
}





}
