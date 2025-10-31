package uni1a;

import clases.Temporada;
import java.util.ArrayList;
import java.util.List;

public class SerieDeTV extends ContenidoAudiovisual {
    private List<Temporada> temporadas = new ArrayList<>();

    public SerieDeTV(String titulo, int duracionEnMinutos, String genero, int cantidadTemporadas) {
        super(titulo, duracionEnMinutos, genero);
        for (int i = 1; i <= cantidadTemporadas; i++) {
            temporadas.add(new Temporada(i, 10)); // por defecto 10 episodios
        }
    }

    // Método para agregar una temporada nueva
    public void agregarTemporada(Temporada temporada) {
        temporadas.add(temporada);
    }

    // Obtener el listado de temporadas
    public List<Temporada> getTemporadas() {
        return temporadas;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles de la serie:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración por episodio: " + getDuracionEnMinutos() + " min");
        System.out.println("Género: " + getGenero());
        System.out.println("Temporadas: " + temporadas.size());
        System.out.println();
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo serie: " + getTitulo() + " con " + temporadas.size() + " temporadas.");
    }
}

