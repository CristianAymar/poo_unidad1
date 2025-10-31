package uni1a;

public class VideoYouTube extends ContenidoAudiovisual {
    private String canal;
    private int likes;

    public VideoYouTube(String titulo, int duracion, String genero, String canal, int likes) {
        super(titulo, duracion, genero);
        this.canal = canal;
        this.likes = likes;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Video YouTube: " + getTitulo() + " | Canal: " + canal + " | Likes: " + likes);
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo video en YouTube...");
    }
}

