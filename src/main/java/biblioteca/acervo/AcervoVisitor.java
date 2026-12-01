package biblioteca.acervo;

import biblioteca.livro.LivroDigital;
import biblioteca.livro.LivroFisico;

public interface AcervoVisitor {
    String visitarSecao(SecaoAcervo secao);
    String visitarLivroFisico(LivroFisico livro);
    String visitarLivroDigital(LivroDigital livro);
}
