package biblioteca;

import java.time.LocalDate;

public class Prestamo {
    
    private Estudiante estudiante;
    private Libro libro;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    private final long ID;


    public Prestamo(Estudiante estudiante, Libro libro, long id){
        this.estudiante=estudiante;
        this.libro=libro;
        fechaPrestamo = LocalDate.now();
        fechaDevolucion=fechaPrestamo.plusDays(15);
        this.ID = id;
    }


    @Override
    public String toString() {
        return "Prestamo [estudiante=" + estudiante + ", libro=" + libro + ", fechaPrestamo=" + fechaPrestamo
                + ", fechaDevolucion=" + fechaDevolucion + "ID = " + ID + "]";
    }


    public Estudiante getEstudiante() {
        return estudiante;
    }


    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }


    public Libro getLibro() {
        return libro;
    }


    public void setLibro(Libro libro) {
        this.libro = libro;
    }


    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }


    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }


    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }


    public long getID() {
        return ID;
    }

    public void cambiarEstudiante(Estudiante estudianteNuevo){
        this.estudiante = estudianteNuevo;
    }


    public Prestamo(long iD) {
        ID = iD;
    }
    

}


