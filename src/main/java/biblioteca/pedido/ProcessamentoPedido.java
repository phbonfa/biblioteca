package biblioteca.pedido;

import biblioteca.cliente.Cliente;
import biblioteca.dados.BD;
import biblioteca.livro.Livro;
import biblioteca.pagamento.CaixaLivraria;
import biblioteca.pagamento.PagamentoDinheiro;
import biblioteca.pagamento.PagamentoStrategy;

public abstract class ProcessamentoPedido {

    private IOperacaoCanal operacaoCanal;
    private float ultimoValorCobrado;

    public final String processarPedido(Cliente cliente, Livro livro, boolean venda) {
        return processarPedido(cliente, livro, venda ? "Venda" : "Emprestimo", new PagamentoDinheiro(), 0.0f);
    }

    public final String processarPedido(Cliente cliente, Livro livro, String tipoOperacao, PagamentoStrategy pagamento) {
        return processarPedido(cliente, livro, tipoOperacao, pagamento, 0.0f);
    }

    public final String processarPedido(Cliente cliente, Livro livro, String tipoOperacao,
                                        PagamentoStrategy pagamento, float percentualDescontoAprovado) {
        boolean isVenda = "Venda".equals(tipoOperacao);
        validarCanalEMidia(livro, isVenda);
        this.operacaoCanal = ServicoCanalFactory.obterOperacao(tipoOperacao);
        executarTransacao(livro, tipoOperacao);

        this.ultimoValorCobrado = 0.0f;
        if (isVenda && pagamento != null) {
            float valorComDesconto = livro.getPrecoVenda().getValorReal() * (1.0f - percentualDescontoAprovado);
            CaixaLivraria caixa = new CaixaLivraria(valorComDesconto);
            float valorFinal = caixa.calcularTotal(pagamento);
            this.ultimoValorCobrado = valorFinal;
            cliente.setTotalGasto(cliente.getTotalGasto() + valorFinal);
        }

        String statusOperacao = this.operacaoCanal.executar();
        String entrega = entregarItem(cliente, livro);
        BD.getInstance().registrarTransacao(statusOperacao + " | " + entrega);
        return entrega;
    }

    public final String cancelarPedido(Cliente cliente, Livro livro, String tipoOperacao) {
        this.operacaoCanal = ServicoCanalFactory.obterOperacao(tipoOperacao);
        boolean cancelado = livro.cancelarOperacao(tipoOperacao);
        if (!cancelado) {
            throw new IllegalStateException("Não é possível cancelar a operação para o estado atual do livro");
        }

        if ("Venda".equals(tipoOperacao)) {
            float valorEstorno = this.ultimoValorCobrado > 0.0f
                    ? this.ultimoValorCobrado
                    : livro.getPrecoVenda().getValorReal();
            cliente.setTotalGasto(Math.max(0.0f, cliente.getTotalGasto() - valorEstorno));
            this.ultimoValorCobrado = 0.0f;
        }

        String statusCancelamento = this.operacaoCanal.cancelar();
        String registro = statusCancelamento + " | Pedido de '" + livro.getTitulo() + "' para " + cliente.getNome();
        BD.getInstance().registrarTransacao(registro);
        return registro;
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
