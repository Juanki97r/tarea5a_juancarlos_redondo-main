package biblioteca;
public class Estudiante {
    
    private String nombre;
    private String apellido;
    private final String DNI;


    public Estudiante(String nombre, String apellido, String dni){
        this.nombre=nombre;
        this.apellido=apellido;
        this.DNI=dni;
    }

    

    public Estudiante(){
        this.nombre = "sin nombre";
        this.apellido = "sin apellido";
        this.DNI = "00000000j";
    }
    
    





    public String getNombre() {
        return nombre;
    }


    public String getApellido() {
        return apellido;
    }


    public String getDNI() {
        return DNI;
    }


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    public void setApellido(String apellido) {
        this.apellido = apellido;
    }


    
    public String toString() {
        return "Estudiante [nombre=" + nombre + ", apellido=" + apellido + ", DNI=" + DNI + "]";
    }


    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((DNI == null) ? 0 : DNI.hashCode());
        return result;
    }


    
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Estudiante other = (Estudiante) obj;
        if (nombre == null) {
            if (other.nombre != null)
                return false;
        } else if (!nombre.equals(other.nombre))
            return false;
        if (apellido == null) {
            if (other.apellido != null)
                return false;
        } else if (!apellido.equals(other.apellido))
            return false;
        if (DNI == null) {
            if (other.DNI != null)
                return false;
        } else if (!DNI.equals(other.DNI))
            return false;
        return true;
    }

    
}
