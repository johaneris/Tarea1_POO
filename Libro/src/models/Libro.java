package models;

/*Implementar una clase Libro con atributos titulo, autor y numPaginas.
Crear un método que devuelva una descripción del libro.*/


public class Libro {

    //variables de instancia (atributos)
    private String titulo;
    private String autor;
    private String numPaginas;
    private String descripcion;

    //constructor
    public Libro(String titulo, String autor, String numPaginas, String descripcion) {
        this.titulo = titulo;
        this.autor = autor;
        this.numPaginas = numPaginas;
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
