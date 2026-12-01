package biblioteca.pedido;

import biblioteca.acervo.MetadadoCompartilhado;
import biblioteca.livro.Livro;

public interface CanalOperacaoFactory {
    Livro criarLivro(Integer codigo, String titulo, String autor, Float valorAquisicao,
                     Float valorReposicao, MetadadoCompartilhado metadado);
    ProcessamentoPedido criarProcessamentoPedido();
}
