package ar.utn.prog2.tp5.ejercicios.ejercicio_10;

import java.util.Date;

// Clase CuentaBancaria
public class CuentaBancaria {
    private String cbu;
    private double saldo;
    private ClaveSeguridad claveSeguridad; // Composición
    private Titular titular; // Asociación bidireccional
    
    public CuentaBancaria(String cbu, double saldoInicial, String clave, Date fechaCreacion) {
        this.cbu = cbu;
        this.saldo = saldoInicial;
        this.claveSeguridad = new ClaveSeguridad(clave, fechaCreacion); // Composición
    }
    

    
    // Getters y Setters
    public String getCbu() { return cbu; }
    public void setCbu(String cbu) { this.cbu = cbu; }
    
    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }
    
    public ClaveSeguridad getClaveSeguridad() { return claveSeguridad; }
    public Titular getTitular() { return titular; }
}