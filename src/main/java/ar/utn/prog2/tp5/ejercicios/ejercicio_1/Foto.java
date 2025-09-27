
package ar.utn.prog2.tp5.ejercicios.ejercicio_1;


// Clase Foto
public class Foto {
    private String imagen;
    private String formato;
    
    public Foto(String imagen, String formato) {
        this.imagen = imagen;
        this.formato = formato;
    }
    
    // Getters y Setters
    public String getImagen() { return imagen; }
    public void setImagen(String imagen) { this.imagen = imagen; }
    
    public String getFormato() { return formato; }
    public void setFormato(String formato) { this.formato = formato; }
}

