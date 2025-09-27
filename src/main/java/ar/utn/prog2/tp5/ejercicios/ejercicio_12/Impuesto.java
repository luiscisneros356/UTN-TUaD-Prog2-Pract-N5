package ar.utn.prog2.tp5.ejercicios.ejercicio_12;

public class Impuesto {
    private double monto;
    private Contribuyente contribuyente; // Asociación unidireccional
  
    
    public Impuesto(double monto, Contribuyente contribuyente, String tipoImpuesto) {
        this.monto = monto;
        this.contribuyente = contribuyente;
       
    }
    
    // Getters y Setters
    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }
    
    public Contribuyente getContribuyente() { return contribuyente; }
    public void setContribuyente(Contribuyente contribuyente) { 
        this.contribuyente = contribuyente; 
    }
    


}