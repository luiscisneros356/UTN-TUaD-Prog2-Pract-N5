package ar.utn.prog2.tp5.ejercicios.ejercicio_11;

public class Cancion {
    private String titulo;
    private Artista artista; // Asociación unidireccional
    
    public Cancion(String titulo, Artista artista) {
        this.titulo = titulo;
        this.artista = artista;
    }
    
    // Getters y Setters
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    
    public Artista getArtista() { return artista; }
    public void setArtista(Artista artista) { this.artista = artista; }
    
    
  
}