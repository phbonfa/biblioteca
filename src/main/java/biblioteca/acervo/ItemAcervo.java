package biblioteca.acervo;

public interface ItemAcervo {
    String exibirEstrutura();
    String aceitar(AcervoVisitor visitor);
}
