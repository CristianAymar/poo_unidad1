package uni1a;

public class Cortometraje extends ContenidoAudiovisual {
    private String director;

    public Cortometraje(String titulo, int duracion, String genero, String director) {
        super(titulo, duracion, genero);
        this.director = director;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Cortometraje: " + getTitulo() + " | Director: " + director);
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo cortometraje...");
    }
}
