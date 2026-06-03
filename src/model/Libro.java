package model;
import model.MaterialBibliografico;

public class Libro extends MaterialBibliografico{
    private String autor;
    private String isbn;
    private String editorial;
    private int paginas;

    
public Libro(String codigo, String titulo, boolean disponible, boolean sePuedePrestar, String autor, String isbn,
            String editorial, int paginas) {
    super(codigo, titulo, disponible, sePuedePrestar);
    this.autor = autor;
    this.isbn = isbn;
    this.editorial = editorial;
    this.paginas = paginas;
    }
}




