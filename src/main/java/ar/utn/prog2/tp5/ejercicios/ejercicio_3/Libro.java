package ar.utn.prog2.tp5.ejercicios.ejercicio_3;

public class Libro {
    private String titulo;
    private String isbn;
    private Autor autor; // Asociación unidireccional
    private Editorial editorial; // Agregación
    
    public Libro(String titulo, String isbn) {
        this.titulo = titulo;
        this.isbn = isbn;
    }
    
    // Métodos para establecer relaciones
    public void asignarAutor(Autor autor) {
        this.autor = autor;
    }
    
    public void asignarEditorial(Editorial editorial) {
        this.editorial = editorial;
    }
    
    // Getters y Setters
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    
    public Autor getAutor() { return autor; }
    public Editorial getEditorial() { return editorial; }
}
