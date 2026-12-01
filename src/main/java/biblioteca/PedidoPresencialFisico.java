package biblioteca;

public class PedidoPresencialFisico extends ProcessamentoPedido {

    @Override
    protected void validarCanalEMidia(Livro livro, boolean venda) {
        if (!(livro instanceof LivroFisico)) {
            throw new IllegalArgumentException("Canal presencial aceita apenas livros físicos");
        }
    }

    @Override
    protected String entregarItem(Cliente cliente, Livro livro) {
        return "Entrega física no balcão: '" + livro.getTitulo() + "' para " + cliente.getNome();
    }
}
