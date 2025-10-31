import clases.Actor;
import clases.Temporada;
import clases.Investigador;

import uni1a.Pelicula;
import uni1a.SerieDeTV;
import uni1a.Documental;
import uni1a.Cortometraje;
import uni1a.VideoYouTube;

public class Main {
    public static void main(String[] args) {

        // Asociación: Película ↔ Actor
        Actor actor1 = new Actor("Emma Stone", 35);
        Pelicula pelicula = new Pelicula("La La Land", 128, "Musical", "Lionsgate");
        pelicula.agregarActor(actor1);

        // Agregación: SerieDeTV ↔ Temporada
        SerieDeTV serie = new SerieDeTV("Breaking Bad", 47, "Drama", 5);
        for (int i = 1; i <= 5; i++) {
            Temporada temporada = new Temporada(i, 10);
            serie.agregarTemporada(temporada);
        }

        // Composición: Documental → Investigador
        Investigador investigador = new Investigador("David Attenborough", "Naturaleza");
        Documental docu = new Documental("Planeta Tierra", 60, "Naturaleza", "Fauna", investigador);

        // Herencia: nuevas subclases
        Cortometraje corto = new Cortometraje("Luz y Sombras", 15, "Drama", "Carlos Ruiz");
        VideoYouTube video = new VideoYouTube("Aprendiendo Java", 10, "Educativo", "TechWorld", 12000);

        // Mostrar resultados
        System.out.println("🎬 " + pelicula.getTitulo() + " - Actores: " + pelicula.getReparto());
        System.out.println("📺 " + serie.getTitulo() + " - Temporadas: " + serie.getTemporadas());
        System.out.println("🎥 " + docu.getTitulo() + " - Investigador: " + docu.getInvestigador().getNombre());
        System.out.println("🎞️ " + corto.getTitulo() + " - Detalles:");
        corto.mostrarDetalles();
        System.out.println("▶️ " + video.getTitulo() + " - Detalles:");
        video.mostrarDetalles();

        // Reproducir ejemplos (métodos sobreescritos)
        System.out.println("\n🔊 Reproduciendo ejemplos:");
        pelicula.reproducir();
        serie.reproducir();
        docu.reproducir();
        corto.reproducir();
        video.reproducir();
    }
}



