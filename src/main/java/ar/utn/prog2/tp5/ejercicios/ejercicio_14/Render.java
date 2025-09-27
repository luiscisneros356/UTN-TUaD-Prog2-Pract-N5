package ar.utn.prog2.tp5.ejercicios.ejercicio_14;

// Clase Render
public class Render {
    private String formato;
    private Proyecto proyecto; // Asociación unidireccional
   
    
    public Render(String formato, Proyecto proyecto) {
        this.formato = formato;
        this.proyecto = proyecto;
       
    }
    
   
    // Getters y Setters
    public String getFormato() { return formato; }
    public void setFormato(String formato) { 
        this.formato = formato; 
     
    }
    
    public Proyecto getProyecto() { return proyecto; }
    public void setProyecto(Proyecto proyecto) { 
        this.proyecto = proyecto; 
      
    }
    
}