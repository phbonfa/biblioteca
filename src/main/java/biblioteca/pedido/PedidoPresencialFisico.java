package biblioteca.pedido;

import biblioteca.cliente.Cliente;
import biblioteca.livro.Livro;

public class PedidoPresencialFisico extends ProcessamentoPedido {

    @Override
    protected void validarCanalEMidia(Livro livro, boolean venda) {
        if (!livro.aceitaCanalPresencial()) {
            throw new IllegalArgumentException("Canal presencial aceita apenas livros físicos");
        }
    }

    @Override
    protected String entregarItem(Cliente cliente, Livro livro) {
        return "Entrega física no balcão: '" + livro.getTitulo() + "' para " + cliente.getNome();
    }
}
