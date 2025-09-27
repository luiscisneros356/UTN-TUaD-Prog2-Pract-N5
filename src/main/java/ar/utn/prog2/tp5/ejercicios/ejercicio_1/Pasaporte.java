package ar.utn.prog2.tp5.ejercicios.ejercicio_1;

import java.util.Date;

// Clase Pasaporte
public class Pasaporte {
    private String numero;
    private Date fechaEmision;
    private Foto foto; // Composición
    private Titular titular; // Asociación bidireccional
    
    public Pasaporte(String numero, Date fechaEmision, Foto foto) {
        this.numero = numero;
        this.fechaEmision = fechaEmision;
        this.foto = foto; // La foto se crea con el pasaporte
    }
    
    // Método para establecer la asociación bidireccional
    public void asignarTitular(Titular titular) {
        this.titular = titular;
        if (titular != null) {
            titular.setPasaporte(this);
        }
    }
    
    // Getters y Setters
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    
    public Date getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(Date fechaEmision) { this.fechaEmision = fechaEmision; }
    
    public Foto getFoto() { return foto; }
    public Titular getTitular() { return titular; }
}