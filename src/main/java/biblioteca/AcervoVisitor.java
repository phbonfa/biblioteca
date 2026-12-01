package biblioteca;

public interface AcervoVisitor {
    String visitarLivroFisico(LivroFisico livro);
    String visitarLivroDigital(LivroDigital livro);
}
