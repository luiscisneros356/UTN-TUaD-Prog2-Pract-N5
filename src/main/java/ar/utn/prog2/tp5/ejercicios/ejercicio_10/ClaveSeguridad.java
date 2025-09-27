package ar.utn.prog2.tp5.ejercicios.ejercicio_10;

import java.util.Date;

public class ClaveSeguridad {
    private String codigo;
    private Date ultimaModificacion;
    
    public ClaveSeguridad(String codigo, Date fechaCreacion) {
        this.codigo = codigo;
        this.ultimaModificacion = fechaCreacion;
    }
    
   
    // Getters y Setters
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public Date getUltimaModificacion() { return ultimaModificacion; }
    public void setUltimaModificacion(Date ultimaModificacion) { 
        this.ultimaModificacion = ultimaModificacion; 
    }
}