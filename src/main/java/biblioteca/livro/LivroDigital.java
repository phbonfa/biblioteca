package biblioteca.livro;

import biblioteca.acervo.AcervoVisitor;
import biblioteca.acervo.MetadadoCompartilhado;

public class LivroDigital extends Livro {

    private String formatoArquivo;
    private boolean dominioPublico;

    public LivroDigital(Integer codigo, String titulo, String autor, Float valorAquisicao,
                        Float valorReposicao, MetadadoCompartilhado metadado) {
        super(codigo, titulo, autor, valorAquisicao, valorReposicao, metadado);
        this.formatoArquivo = "EPUB";
        this.dominioPublico = true;
    }

    public LivroDigital(Integer codigo, String titulo, String autor, Float valorAquisicao,
                        Float valorReposicao, MetadadoCompartilhado metadado,
                        String formatoArquivo, boolean dominioPublico) {
        super(codigo, titulo, autor, valorAquisicao, valorReposicao, metadado);
        this.formatoArquivo = formatoArquivo;
        this.dominioPublico = dominioPublico;
    }

    @Override
    public boolean extraviar() {
        return false;
    }

    public String getFormatoArquivo() {
        return formatoArquivo;
    }

    public void setFormatoArquivo(String formatoArquivo) {
        this.formatoArquivo = formatoArquivo;
    }

    public boolean isDominioPublico() {
        return dominioPublico;
    }

    public void setDominioPublico(boolean dominioPublico) {
        this.dominioPublico = dominioPublico;
    }

    @Override
    public boolean aceitaCanalPresencial() {
        return false;
    }

    @Override
    public boolean aceitaCanalOnline() {
        return true;
    }

    @Override
    public String aceitar(AcervoVisitor visitor) {
        return visitor.visitarLivroDigital(this);
    }

    @Override
    public LivroDigital clone() throws CloneNotSupportedException {
        return (LivroDigital) super.clone();
    }
}