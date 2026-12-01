package biblioteca.livro;

import biblioteca.acervo.MetadadoCompartilhado;
import biblioteca.livro.estado.LivroEstado;
import biblioteca.pagamento.PrecoReal;

public class LivroMemento {
    private final Integer codigo;
    private final String titulo;
    private final String autor;
    private final Float valorAquisicao;
    private final Float valorReposicao;
    private final PrecoReal precoVendaSalvo;
    private final MetadadoCompartilhado metadadoSalvo;
    private final LivroEstado estadoSalvo;

    public LivroMemento(Integer codigo, String titulo, String autor, Float valorAquisicao,
                        Float valorReposicao, PrecoReal precoVendaSalvo,
                        MetadadoCompartilhado metadadoSalvo, LivroEstado estadoSalvo) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.valorAquisicao = valorAquisicao;
        this.valorReposicao = valorReposicao;
        this.precoVendaSalvo = precoVendaSalvo;
        this.metadadoSalvo = metadadoSalvo;
        this.estadoSalvo = estadoSalvo;
    }

    public Integer getCodigo() { return codigo; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public Float getValorAquisicao() { return valorAquisicao; }
    public Float getValorReposicao() { return valorReposicao; }
    public PrecoReal getPrecoVendaSalvo() { return precoVendaSalvo; }
    public MetadadoCompartilhado getMetadadoSalvo() { return metadadoSalvo; }
    public LivroEstado getEstadoSalvo() { return estadoSalvo; }
}
