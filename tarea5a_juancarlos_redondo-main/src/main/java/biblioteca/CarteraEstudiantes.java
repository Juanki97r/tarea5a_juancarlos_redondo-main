package biblioteca;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class CarteraEstudiantes {

    private ArrayList<Estudiante> estudiantes;

    public CarteraEstudiantes() {
        estudiantes = new ArrayList<>(100);
    }

    public int cantidad() {
        return estudiantes.size();
    }

    public boolean estaVacia() {
        return estudiantes.isEmpty();
    }

    public Estudiante obtener(int pos) {
        return estudiantes.get(pos);

    }

    public void cambiar(int pos, Estudiante estudianteNuevo) {
        estudiantes.set(pos, estudianteNuevo);
    }

    public void guardar(Estudiante estudianteNuevo) {
        estudiantes.addLast(estudianteNuevo);
    }

    public void eliminar(int pos) {
        estudiantes.remove(pos);
    }

    public void imprimir() {
        System.out.println(estudiantes);
    }

    public void ordenarDni(){
        Collections.sort(estudiantes,(e1, e2)-> e1.getDNI().compareTo(e2.getDNI()));
    }

    // public int busquedaBinaria(String dni){
    //     ordenarDni();
    //     return Collections.binarySearch(dni,es , (e1, e2)-> e1.getDNI().compareTo(e2.getDNI())); 
    // }
}
