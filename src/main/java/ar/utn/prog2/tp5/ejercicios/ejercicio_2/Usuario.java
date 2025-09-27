package ar.utn.prog2.tp5.ejercicios.ejercicio_2;

// Clase Usuario
public class Usuario {
    private String nombre;
    private String dni;
    private Celular celular;
    
    public Usuario(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }
    
    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
    
    public Celular getCelular() { return celular; }
    public void setCelular(Celular celular) { 
        this.celular = celular;
    }
}