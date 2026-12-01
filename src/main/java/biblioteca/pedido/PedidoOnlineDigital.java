package biblioteca.pedido;

import biblioteca.cliente.Cliente;
import biblioteca.livro.Livro;
import biblioteca.livro.LivroDigital;

public class PedidoOnlineDigital extends ProcessamentoPedido {

    @Override
    protected void validarCanalEMidia(Livro livro, boolean venda) {
        if (!livro.aceitaCanalOnline()) {
            throw new IllegalArgumentException("Canal online aceita apenas livros digitais");
        }
        LivroDigital digital = (LivroDigital) livro;
        if (!venda && !digital.isDominioPublico()) {
            throw new IllegalArgumentException("Empréstimo online permitido apenas para obras em domínio público");
        }
    }

    @Override
    protected String entregarItem(Cliente cliente, Livro livro) {
        return "Link digital enviado para " + cliente.getEmail() + ": '" + livro.getTitulo() + "'";
    }
}
