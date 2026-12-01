package biblioteca;

public interface ItemAcervo {
    String exibirEstrutura();
    String aceitar(AcervoVisitor visitor);
}
