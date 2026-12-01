package biblioteca;

public abstract class ProcessamentoPedido {

    private IOperacaoCanal operacaoCanal;

    public final String processarPedido(Cliente cliente, Livro livro, boolean venda) {
        return processarPedido(cliente, livro, venda ? "Venda" : "Emprestimo", new PagamentoDinheiro());
    }

    public final String processarPedido(Cliente cliente, Livro livro, String tipoOperacao, PagamentoStrategy pagamento) {
        boolean isVenda = "Venda".equals(tipoOperacao);
        validarCanalEMidia(livro, isVenda);
        this.operacaoCanal = ServicoCanalFactory.obterOperacao(tipoOperacao);
        executarTransacao(livro, tipoOperacao);

        if (isVenda && pagamento != null) {
            CaixaLivraria caixa = new CaixaLivraria(livro.getPrecoVenda());
            float valorFinal = caixa.calcularTotal(pagamento);
            cliente.setTotalGasto(cliente.getTotalGasto() + valorFinal);
        }

        String statusOperacao = this.operacaoCanal.executar();
        String entrega = entregarItem(cliente, livro);
        BD.getInstance().registrarTransacao(statusOperacao + " | " + entrega);
        return entrega;
    }

    public IOperacaoCanal getOperacaoCanal() {
        return operacaoCanal;
    }

    protected abstract void validarCanalEMidia(Livro livro, boolean venda);

    protected void executarTransacao(Livro livro, String tipoOperacao) {
        boolean sucesso;
        if ("Venda".equals(tipoOperacao)) {
            sucesso = livro.vender();
        } else if ("Emprestimo".equals(tipoOperacao)) {
            sucesso = livro.alugar();
        } else if ("Reserva".equals(tipoOperacao)) {
            sucesso = livro.reservar();
        } else {
            throw new IllegalArgumentException("Operação inválida");
        }
        if (!sucesso) {
            throw new IllegalStateException("Livro indisponível para esta operação");
        }
    }

    protected abstract String entregarItem(Cliente cliente, Livro livro);
}
