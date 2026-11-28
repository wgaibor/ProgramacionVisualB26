public class Persona {
    String nombre;
    private String direccion;
    private String telefono;
    private String dni;

    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    public String getTelefono() {
        return telefono;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    public String getDni() {
        return dni;
    }
    public void setDni(String dni) {
        this.dni = dni;
    }
    
    public String saludar() {
        return "Hola que tal, me presento mi nombre es "+this.nombre;
    }

}
