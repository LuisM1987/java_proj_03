package model;
import model.MaterialBibliografico;

public class Tesis extends MaterialBibliografico {
    private String autor;
    private String carrera;
    private String director;
    private int anio;

    
public Tesis(String autor, String carrera, String director, int anio) {
    super(codigo, titulo, disponible, sePuedePrestar);
    this.autor = autor;
    this.carrera = carrera;
    this.director = director;
    this.anio = anio;
    }
}