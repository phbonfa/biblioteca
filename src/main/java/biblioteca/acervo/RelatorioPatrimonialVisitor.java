package biblioteca.acervo;

import biblioteca.livro.LivroDigital;
import biblioteca.livro.LivroFisico;

public class RelatorioPatrimonialVisitor implements AcervoVisitor {

    public String exibir(ItemAcervo item) {
        return item.aceitar(this);
    }

    @Override
    public String visitarSecao(SecaoAcervo secao) {
        StringBuilder sb = new StringBuilder();
        sb.append("[Patrimônio Seção: ").append(secao.getNome()).append("]\n");
        for (ItemAcervo item : secao.getItens()) {
            sb.append(item.aceitar(this)).append("\n");
        }
        return sb.toString().trim();
    }

    @Override
    public String visitarLivroFisico(LivroFisico livro) {
        float valorDepreciado = livro.getValorAquisicao() * 0.8f;
        return "LivroFísico{codigo=" + livro.getCodigo() + ", titulo='" + livro.getTitulo() + '\'' +
                ", paginas=" + livro.getNumeroPaginas() + ", valorAquisicao=" + livro.getValorAquisicao() +
                ", valorDepreciado=" + valorDepreciado + '}';
    }

    @Override
    public String visitarLivroDigital(LivroDigital livro) {
        return "LivroDigital{codigo=" + livro.getCodigo() + ", titulo='" + livro.getTitulo() + '\'' +
                ", formato='" + livro.getFormatoArquivo() + '\'' + ", dominioPublico=" + livro.isDominioPublico() +
                ", valorLicenca=" + livro.getValorAquisicao() + '}';
    }
}