package uni1a;

import clases.Actor;
import java.util.ArrayList;
import java.util.List;

public class Pelicula extends ContenidoAudiovisual {
    private List<Actor> reparto = new ArrayList<>();
    private String estudio;

    public Pelicula(String titulo, int duracionEnMinutos, String genero, String estudio) {
        super(titulo, duracionEnMinutos, genero);
        this.estudio = estudio;
    }

    // Método para agregar actores
    public void agregarActor(Actor actor) {
        reparto.add(actor);
    }

    // Obtener el listado de actores
    public List<Actor> getReparto() {
        return reparto;
    }

    public String getEstudio() {
        return estudio;
    }

    public void setEstudio(String estudio) {
        this.estudio = estudio;
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo película: " + getTitulo());
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles de la película:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración: " + getDuracionEnMinutos() + " minutos");
        System.out.println("Género: " + getGenero());
        System.out.println("Estudio: " + estudio);
        System.out.println("Actores: " + reparto);
        System.out.println();
    }
}
