package biblioteca.livro;

import biblioteca.acervo.AcervoVisitor;
import biblioteca.acervo.MetadadoCompartilhado;

public class LivroFisico extends Livro {

    private int numeroPaginas;

    public LivroFisico(Integer codigo, String titulo, String autor, Float valorAquisicao,
                       Float valorReposicao, MetadadoCompartilhado metadado) {
        super(codigo, titulo, autor, valorAquisicao, valorReposicao, metadado);
        this.numeroPaginas = 200;
    }

    public LivroFisico(Integer codigo, String titulo, String autor, Float valorAquisicao,
                       Float valorReposicao, MetadadoCompartilhado metadado, int numeroPaginas) {
        super(codigo, titulo, autor, valorAquisicao, valorReposicao, metadado);
        this.numeroPaginas = numeroPaginas;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    @Override
    public boolean aceitaCanalPresencial() {
        return true;
    }

    @Override
    public boolean aceitaCanalOnline() {
        return false;
    }

    @Override
    public String aceitar(AcervoVisitor visitor) {
        return visitor.visitarLivroFisico(this);
    }

    @Override
    public LivroFisico clone() throws CloneNotSupportedException {
        return (LivroFisico) super.clone();
    }
}
