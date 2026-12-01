package biblioteca;

public interface AcervoVisitor {
    String visitarSecao(SecaoAcervo secao);
    String visitarLivroFisico(LivroFisico livro);
    String visitarLivroDigital(LivroDigital livro);
}
