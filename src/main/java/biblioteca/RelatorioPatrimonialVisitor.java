package biblioteca;

public class RelatorioPatrimonialVisitor implements AcervoVisitor {

    public String exibir(Livro livro) {
        return livro.aceitar(this);
    }

    @Override
    public String visitarLivroFisico(LivroFisico livro) {
        float valorDepreciado = livro.getValorAquisicao() * 0.8f;
        return "LivroFísico{" +
                "codigo=" + livro.getCodigo() +
                ", titulo='" + livro.getTitulo() + '\'' +
                ", paginas=" + livro.getNumeroPaginas() +
                ", valorAquisicao=" + livro.getValorAquisicao() +
                ", valorDepreciado=" + valorDepreciado +
                '}';
    }

    @Override
    public String visitarLivroDigital(LivroDigital livro) {
        return "LivroDigital{" +
                "codigo=" + livro.getCodigo() +
                ", titulo='" + livro.getTitulo() + '\'' +
                ", formato='" + livro.getFormatoArquivo() + '\'' +
                ", dominioPublico=" + livro.isDominioPublico() +
                ", valorLicenca=" + livro.getValorAquisicao() +
                '}';
    }
}
