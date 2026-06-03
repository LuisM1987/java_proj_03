package model;
import model.MaterialBibliografico;

public class Revista extends MaterialBibliografico {
    private int edicion;
    private int mesPublicacion;
    private String categoria;

public Revista(int edicion, int mesPublicacion, String categoria) {
    super(codigo, titulo, disponible, sePuedePrestar);
    this.edicion = edicion;
    this.mesPublicacion = mesPublicacion;
    this.categoria = categoria;
    }
}