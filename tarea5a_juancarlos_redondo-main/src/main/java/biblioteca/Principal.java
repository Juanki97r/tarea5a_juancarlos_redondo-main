package biblioteca;

import javax.swing.JOptionPane;

public class Principal {
    public static void main(String[] args) {
        CatalogoLibros catalogo1 = new CatalogoLibros();
        // Crear libros con ISBN diferente
        Libro libro1 = new Libro("Don Quijote", "Miguel de Cervantes", 1605, "9788491731597", Genero.NOVELA, true);
        Libro libro2 = new Libro("Cien años de soledad", "Gabriel García Márquez", 1967, "9788440308726",
                Genero.FICCION, true);

        // Crear dos libros con el mismo ISBN
        Libro libro3 = new Libro("1984", "George Orwell", 1949, "9788499890944", Genero.FICCION, true);
        Libro libro4 = new Libro("1984 - Edición especial", "George Orwell", 1949, "9788499890944", Genero.FICCION,
                true);

        // Crear 5 libros adicionales, 3 con el mismo autor
        Libro libro5 = new Libro("Harry Potter and the Philosopher's Stone", "J.K. Rowling", 1997, "9780747532699",
                Genero.FICCION, true);
        Libro libro6 = new Libro("Harry Potter and the Chamber of Secrets", "J.K. Rowling", 1998, "9780747538493",
                Genero.FICCION, true);
        Libro libro7 = new Libro("Harry Potter and the Prisoner of Azkaban", "J.K. Rowling", 1999, "9780747542155",
                Genero.FICCION, true);
        Libro libro8 = new Libro("The Shining", "Stephen King", 1977, "9780307743657", Genero.NOVELA, true);
        Libro libro9 = new Libro("Murder on the Orient Express", "Agatha Christie", 1934, "9780062693662",
                Genero.NOVELA, true);

        System.out.println("=== DATOS DE LOS LIBROS ===\n");
        System.out.println("Libro 1: " + libro1);
        System.out.println("Libro 2: " + libro2);
        System.out.println("Libro 3: " + libro3);
        System.out.println("Libro 4: " + libro4);
        System.out.println("Libro 5: " + libro5);
        System.out.println("Libro 6: " + libro6);
        System.out.println("Libro 7: " + libro7);
        System.out.println("Libro 8: " + libro8);
        System.out.println("Libro 9: " + libro9);

        System.out.println("\n=== PRUEBA DE MÉTODOS PRESTAR Y DEVOLVER ===\n");

        // Prueba con libro1
        System.out.println("Libro 1 - Disponible: " + libro1.isDisponible());
        libro1.prestar();
        System.out.println("Después de prestar - Disponible: " + libro1.isDisponible());
        libro1.devolver();
        System.out.println("Después de devolver - Disponible: " + libro1.isDisponible());

        // Prueba con libro2
        System.out.println("\nLibro 2 - Disponible: " + libro2.isDisponible());
        libro2.prestar();
        System.out.println("Después de prestar - Disponible: " + libro2.isDisponible());
        libro2.prestar(); // Intenta prestar de nuevo (no debe cambiar)
        System.out.println("Intenta prestar de nuevo - Disponible: " + libro2.isDisponible());
        libro2.devolver();
        System.out.println("Después de devolver - Disponible: " + libro2.isDisponible());

        System.out.println("\n=== HASHCODE DE LOS LIBROS ===\n");
        System.out.println("Hashcode Libro 1: " + libro1.hashCode());
        System.out.println("Hashcode Libro 2: " + libro2.hashCode());
        System.out.println("Hashcode Libro 3: " + libro3.hashCode());
        System.out.println("Hashcode Libro 4: " + libro4.hashCode());
        System.out.println("Hashcode Libro 5: " + libro5.hashCode());
        System.out.println("Hashcode Libro 6: " + libro6.hashCode());
        System.out.println("Hashcode Libro 7: " + libro7.hashCode());
        System.out.println("Hashcode Libro 8: " + libro8.hashCode());
        System.out.println("Hashcode Libro 9: " + libro9.hashCode());

        System.out.println("\n=== VERIFICACIÓN DE HASHCODES ===\n");
        System.out.println("¿Libro 3 y Libro 4 tienen el mismo hashcode? " +
                (libro3.hashCode() == libro4.hashCode()));
        System.out.println("¿Libro 1 tiene diferente hashcode que Libro 3? " +
                (libro1.hashCode() != libro3.hashCode()));
        System.out.println("¿Libro 2 tiene diferente hashcode que Libro 4? " +
                (libro2.hashCode() != libro4.hashCode()));

        System.out.println("\n=== PRUEBA DEL MÉTODO EQUALS ===\n");
        System.out.println("¿Libro 3 equals Libro 4? " + libro3.equals(libro4));
        System.out.println("¿Libro 1 equals Libro 2? " + libro1.equals(libro2));

        System.out.println("------PROBANDO CATALOGO--------");

        catalogo1.guardar(libro1);
        catalogo1.guardar(libro2);
        catalogo1.guardar(libro3);
        catalogo1.guardar(libro4);
        catalogo1.guardar(libro5);
        catalogo1.guardar(libro6);
        catalogo1.guardar(libro7);
        catalogo1.guardar(libro8);
        catalogo1.guardar(libro9);

        System.out.println(catalogo1.buscarAutor("J.K. ROWLING"));

        String mensaje = """
                Seleciona 1 opción:
                1- Añadir un libro al catálogo
                2- Ver tamaño del catálogo
                3- Eliminar un libro por posicion
                4- Eliminar libro por isbn
                5- Cambiar libro de posición
                6- Ver libro por posicion
                7- Ver libros de un mismo autor
                8- Ver libro por isbn
                9- Mostrar catálogo
                10- Ver libro IndexOf
                0- SALIR
                """;

          boolean control;

        do{
           control = true; 
        int opcion = Integer.parseInt(JOptionPane.showInputDialog(mensaje));
       
            switch (opcion) {
                case 1 -> { catalogo1.guardar(libro1);
                    JOptionPane.showMessageDialog(null, "Se ha guardado el libro 1");
                }

                case 2 -> { System.out.println(catalogo1.cantidad());}

                case 3 -> {catalogo1.eliminar(3);
                    JOptionPane.showMessageDialog(null, "Se ha elimidado el libro de la posicion 3");
                }

                case 4 -> {catalogo1.eliminarPorIsbn("9780747532699");
                    JOptionPane.showMessageDialog(null, "Eliminado el libro de ISBN: 9780747532699");
                }
                case 5 -> {catalogo1.cambiar(4,libro7);
                    JOptionPane.showMessageDialog(null, "Cambiado el libro 5 por el 7");
                }
                case 6 -> {System.out.println(catalogo1.obtener(6));
                    
                }
                case 7 -> {System.out.println(catalogo1.buscarAutor("j.k. rowling"));
                    JOptionPane.showMessageDialog(null, "Aqui tienes los libros de Jk Rowling");
                }
                case 8 -> {System.out.println(catalogo1.buscarIsbn("9788499890944"));}
                case 9 -> {System.out.println(catalogo1.cantidad());}
                case 10 -> {System.out.println(catalogo1.buscar(libro2));}
                










                case 0 -> { control =false;}
            }
    
    
    }while(control);
    }
}