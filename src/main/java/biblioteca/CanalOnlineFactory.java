package biblioteca;

public class CanalOnlineFactory implements CanalOperacaoFactory {

    @Override
    public Livro criarLivro(Integer codigo, String titulo, String autor, Float valorAquisicao,
                            Float valorReposicao, MetadadoCompartilhado metadado) {
        return new LivroDigital(codigo, titulo, autor, valorAquisicao, valorReposicao, metadado);
    }

    @Override
    public ProcessamentoPedido criarProcessamentoPedido() {
        return new PedidoOnlineDigital();
    }
}
