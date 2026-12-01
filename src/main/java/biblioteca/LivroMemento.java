package biblioteca;

public class LivroMemento {

    private final String titulo;
    private final String autor;
    private final Float valorAquisicao;
    private final Float valorReposicao;
    private final LivroEstado estadoSalvo;

    public LivroMemento(String titulo, String autor, Float valorAquisicao,
                        Float valorReposicao, LivroEstado estadoSalvo) {
        this.titulo = titulo;
        this.autor = autor;
        this.valorAquisicao = valorAquisicao;
        this.valorReposicao = valorReposicao;
        this.estadoSalvo = estadoSalvo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public Float getValorAquisicao() {
        return valorAquisicao;
    }

    public Float getValorReposicao() {
        return valorReposicao;
    }

    public LivroEstado getEstadoSalvo() {
        return estadoSalvo;
    }
}
