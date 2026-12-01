package biblioteca.acervo;

import biblioteca.livro.LivroDigital;
import biblioteca.livro.LivroFisico;

public class ExportadorCatalogoVisitor implements AcervoVisitor {

    public String exportar(ItemAcervo item) {
        return item.aceitar(this);
    }

    @Override
    public String visitarSecao(SecaoAcervo secao) {
        StringBuilder sb = new StringBuilder();
        sb.append("<secao nome=\"").append(secao.getNome()).append("\">\n");
        for (ItemAcervo item : secao.getItens()) {
            sb.append("  ").append(item.aceitar(this)).append("\n");
        }
        sb.append("</secao>");
        return sb.toString();
    }

    @Override
    public String visitarLivroFisico(LivroFisico livro) {
        return "<livro tipo=\"fisico\" codigo=\"" + livro.getCodigo() +
                "\" titulo=\"" + livro.getTitulo() +
                "\" precoBRL=\"" + livro.getPrecoVenda().getValorReal() +
                "\" estado=\"" + livro.getEstado().getEstado() + "\"/>";
    }

    @Override
    public String visitarLivroDigital(LivroDigital livro) {
        return "<livro tipo=\"digital\" codigo=\"" + livro.getCodigo() +
                "\" titulo=\"" + livro.getTitulo() +
                "\" precoBRL=\"" + livro.getPrecoVenda().getValorReal() +
                "\" estado=\"" + livro.getEstado().getEstado() + "\"/>";
    }
}
