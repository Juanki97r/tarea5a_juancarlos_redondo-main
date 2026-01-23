package biblioteca;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

public class MainPrestamos {
    public static void main(String[] args) {
        // Crear lista de estudiantes
        CarteraEstudiantes estudiantes = new CarteraEstudiantes();

        // Crear 5 estudiantes y añadirlos a la lista
        Estudiante est1 = new Estudiante("Juan", "García", "12345678A");
        Estudiante est2 = new Estudiante("María", "López", "87654321B");
        Estudiante est3 = new Estudiante("Carlos", "Martínez", "11223344C");
        Estudiante est4 = new Estudiante("Ana", "Rodríguez", "55667788D");
        Estudiante est5 = new Estudiante("Pedro", "Sánchez", "99887766E");
        Estudiante est6 = new Estudiante("Juan Carlos", "Redondo", "09079907J");

        estudiantes.guardar(est1);
        estudiantes.guardar(est2);
        estudiantes.guardar(est3);
        estudiantes.guardar(est4);
        estudiantes.guardar(est5);
        estudiantes.guardar(est6);

        CatalogoLibros catalogo = new CatalogoLibros();

        // Crear 5 libros
        Libro libro1 = new Libro("El Quijote", "Miguel de Cervantes", 1605, "1234567890123", Genero.NOVELA, true);
        Libro libro2 = new Libro("Cien años de soledad", "Gabriel García Márquez", 1967, "2345678901234", Genero.NOVELA,
                true);
        Libro libro3 = new Libro("1984", "George Orwell", 1949, "3456789012345", Genero.FICCION, true);
        Libro libro4 = new Libro("Rimas y leyendas", "Gustavo Adolfo Bécquer", 1871, "4567890123456", Genero.POESIA,
                false);
        Libro libro5 = new Libro("El Corte Inglés", "Anónimo", 2020, "5678901234567", Genero.RELATO, true);

        catalogo.guardar(libro1);
        catalogo.guardar(libro2);
        catalogo.guardar(libro3);
        catalogo.guardar(libro4);
        catalogo.guardar(libro5);

        String mensaje = """
                Introduce la opción que quieres ejecutar:
                1 - Ver los libros
                2 - Ver los estudiantes
                3 - Hacer un Prestamo
                """;
        int opcion = 1;

        try {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(mensaje));

        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(null, "No has introducido un número");
        }
        if (opcion < 1 || opcion > 3) {
            JOptionPane.showMessageDialog(null, "La opción seleccionada no esta disponible");

        }
        switch (opcion) {
            case 1 -> {
                catalogo.imprimir();
            }

            case 2 -> {
                estudiantes.imprimir();
            }

            case 3 -> {
                
                //PARA HACER UN PRESTAMO POR CONSOLA CON ESTUDIANTES Y LIBROS CREADOS:

                Prestamo prestamo;
                JOptionPane.showMessageDialog(null, "Vas a hacer un prestamo");
                String dniEstusiante = JOptionPane.showInputDialog("Introduce tu dni");
                String nombreLibro = JOptionPane.showInputDialog("¿Que libro quieres llevarte?");
                Estudiante estPrestamo = new Estudiante();
                Libro libroPrestamo = new Libro();
                try{
                for (int i = 0, j = 0; i < estudiantes.cantidad() && j < catalogo.cantidad(); i++, j++) {
                    Estudiante estudianteRef = estudiantes.obtener(i);
                    Libro libroRef = catalogo.obtener(j);

                    if (dniEstusiante.equalsIgnoreCase(estudianteRef.getDNI())) {
                        estPrestamo = estudianteRef;
                    } 
                    
                    
                    if (nombreLibro.equalsIgnoreCase(libroRef.getTitulo()) && libroRef.isDisponible()) {
                        libroPrestamo = libroRef;
                    } 
                }
               
                prestamo = new Prestamo(estPrestamo, libroPrestamo, 1);
                String confirmacionPrestamo = """
                         Estos son los datos de tu prestamo :
                        - %s
                         """.formatted(prestamo);
                JOptionPane.showMessageDialog(null, confirmacionPrestamo);
                
            } catch (IllegalArgumentException iae){
                    JOptionPane.showMessageDialog(null, "El prestamo no ha podido realizarse");
                }


            //PRESTAMOS HECHOS MANUALMENTE
            
            Prestamo p2= new Prestamo(est1, libro2, 2);
            Prestamo p3= new Prestamo(est3, libro1, 3);
            Prestamo p4= new Prestamo(est6, libro3, 4);
            Prestamo p5= new Prestamo(est5, libro4, 5);
            Prestamo p6= new Prestamo(est2, libro5, 6);

            ListaPrestamos listaPrestamos = new ListaPrestamos();

            listaPrestamos.guardar(p2);
            listaPrestamos.guardar(p3);
            listaPrestamos.guardar(p4);
            listaPrestamos.guardar(p5);
            listaPrestamos.guardar(p6);


            listaPrestamos.busquedaPorAlumno(est6);
            listaPrestamos.busquedaBinaria(3);
            listaPrestamos.eliminar(4);
            

                

            }

        }
    }
}
