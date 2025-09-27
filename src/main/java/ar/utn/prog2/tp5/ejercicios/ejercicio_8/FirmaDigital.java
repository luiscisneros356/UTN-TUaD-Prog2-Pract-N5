package ar.utn.prog2.tp5.ejercicios.ejercicio_8;

// Clase FirmaDigital
public class FirmaDigital {
    private String codigoHash;
    private String fecha;
    private Usuario usuario; // Agregación

    public FirmaDigital(String codigoHash, String fecha) {
        this.codigoHash = codigoHash;
        this.fecha = fecha;
    }

    // Método para establecer agregación con Usuario
    public void asignarUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    // Getters y Setters
    public String getCodigoHash() { return codigoHash; }
    public void setCodigoHash(String codigoHash) { this.codigoHash = codigoHash; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public Usuario getUsuario() { return usuario; }
}