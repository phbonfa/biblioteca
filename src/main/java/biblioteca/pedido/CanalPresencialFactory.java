package biblioteca.pedido;

import biblioteca.acervo.MetadadoCompartilhado;
import biblioteca.livro.Livro;
import biblioteca.livro.LivroFisico;

public class CanalPresencialFactory implements CanalOperacaoFactory {

    @Override
    public Livro criarLivro(Integer codigo, String titulo, String autor, Float valorAquisicao,
                            Float valorReposicao, MetadadoCompartilhado metadado) {
        return new LivroFisico(codigo, titulo, autor, valorAquisicao, valorReposicao, metadado);
    }

    @Override
    public ProcessamentoPedido criarProcessamentoPedido() {
        return new PedidoPresencialFisico();
    }
}
