package uni1a;

import clases.Investigador;

public class Documental extends ContenidoAudiovisual {
    private Investigador investigador;
    private String tema;

    public Documental(String titulo, int duracionEnMinutos, String genero, String tema, Investigador investigador) {
        super(titulo, duracionEnMinutos, genero);
        this.tema = tema;
        this.investigador = investigador;
    }

    public Investigador getInvestigador() {
        return investigador;
    }

    public void setInvestigador(Investigador investigador) {
        this.investigador = investigador;
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    @Override
    public void reproducir() {
        System.out.println("🎥 Reproduciendo documental: " + getTitulo() +
                           " | Investigador: " + investigador.getNombre());
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del documental:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración: " + getDuracionEnMinutos() + " minutos");
        System.out.println("Género: " + getGenero());
        System.out.println("Tema: " + tema);
        if (investigador != null) {
            System.out.println("Investigador: " + investigador.getNombre() +
                               " | Especialidad: " + investigador.getEspecialidad());
        }
        System.out.println();
    }
}
