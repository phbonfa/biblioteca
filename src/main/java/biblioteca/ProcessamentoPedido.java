package biblioteca;

public abstract class ProcessamentoPedido {

    public final String processarPedido(Cliente cliente, Livro livro, boolean venda) {
        validarCanalEMidia(livro, venda);
        executarTransacao(livro, venda);
        String entrega = entregarItem(cliente, livro);
        BD.getInstance().registrarTransacao(entrega);
        return entrega;
    }

    protected abstract void validarCanalEMidia(Livro livro, boolean venda);

    protected void executarTransacao(Livro livro, boolean venda) {
        boolean sucesso = venda ? livro.vender() : livro.alugar();
        if (!sucesso) {
            throw new IllegalStateException("Livro indisponível para esta operação");
        }
    }

    protected abstract String entregarItem(Cliente cliente, Livro livro);
}
