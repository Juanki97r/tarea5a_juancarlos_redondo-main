package biblioteca;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;

public class ListaPrestamos {
    private ArrayList<Prestamo> listaPrestamos;

    public ListaPrestamos() {
        listaPrestamos = new ArrayList<>(100);
    }

    public void guardar(Prestamo prestamo) {
        listaPrestamos.addLast(prestamo);
    }

    public void eliminar(int pos) {
        listaPrestamos.remove(pos);
    }

    public void cambiarEstudiante(long id, Estudiante estudianteNuevo) {
        Prestamo prestamoref;
        for (int i = 0; i < listaPrestamos.size(); i++) {
            prestamoref = listaPrestamos.get(i);
            if (id == prestamoref.getID()) {
                prestamoref.cambiarEstudiante(estudianteNuevo);
            }
        }
    }

    public Prestamo busquedaSecuencial(long id) {
        Prestamo prestamoref;
        for (int i = 0; i < listaPrestamos.size(); i++) {
            prestamoref = listaPrestamos.get(i);
            if (id == prestamoref.getID()) {
                return prestamoref;
            }
        }
        return null;
    }

    public Prestamo busquedaPorLibro(Libro libro) {
        Prestamo prestamoref;
        for (int i = 0; i < listaPrestamos.size(); i++) {
            prestamoref = listaPrestamos.get(i);
            if (libro.getIsbn() == prestamoref.getLibro().getIsbn()) {
                return prestamoref;
            }
        }
        return null;
    }
    
    public Prestamo busquedaPorAlumno (Estudiante estudiante){
        Prestamo prestamoref;
        for (int i = 0; i < listaPrestamos.size(); i++) {
            prestamoref = listaPrestamos.get(i);
            if (estudiante.getDNI() == prestamoref.getEstudiante().getDNI()) {
                return prestamoref;
            }
        }
        return null;
    }

    public Prestamo buscarCaducados(){
        Prestamo prestamoref;
        LocalDate fechaHoy = LocalDate.now();
        for (int i = 0; i < listaPrestamos.size(); i++) {
            prestamoref = listaPrestamos.get(i);
            if(fechaHoy.isAfter(prestamoref.getFechaDevolucion())){
                return prestamoref;
            }
        }
        return null;
    }

    public Prestamo caducaFecha(LocalDate fecha){
        Prestamo prestamoref;
        
        for (int i = 0; i < listaPrestamos.size(); i++) {
            prestamoref = listaPrestamos.get(i);
            if(fecha.equals(prestamoref.getFechaDevolucion())){
                return prestamoref;
            }
        }

        return null;
    }

    public void ordenarPorId(){
        Collections.sort(listaPrestamos,(p1, p2)-> Long.compare(p1.getID(), p2.getID()));
    }

    public int busquedaBinaria(int indice){
        Prestamo prestamoRef = new Prestamo(indice);
        ordenarPorId();
        return Collections.binarySearch(listaPrestamos, prestamoRef ,(p1, p2)-> Long.compare(p1.getID(), p2.getID()));
    }

    public void ordenarPorFechIn(){
        Collections.sort(listaPrestamos, (p1,p2)-> p1.getFechaPrestamo().compareTo(p2.getFechaPrestamo()));
    }

    public void ordenarPorFechDev(){
        Collections.sort(listaPrestamos, (p1,p2)-> p1.getFechaDevolucion().compareTo(p2.getFechaDevolucion()));

    }

    public void ordenarPorTitulo(){
        Collections.sort(listaPrestamos, (p1,p2)-> p1.getLibro().getTitulo().compareTo(p2.getLibro().getTitulo()));

    }

    public void ordenarPorNomEst(){
        Collections.sort(listaPrestamos, (p1,p2)-> p1.getEstudiante().getNombre().compareTo(p2.getEstudiante().getNombre()));

    }


}
