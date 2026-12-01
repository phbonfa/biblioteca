package biblioteca.atendimento;

import biblioteca.cliente.Cliente;
import biblioteca.dados.BD;
import biblioteca.livro.Livro;
import biblioteca.livro.LivroFisico;
import biblioteca.pagamento.CaixaLivraria;
import biblioteca.pagamento.PagamentoStrategy;
import biblioteca.pedido.CanalOperacaoFactory;
import biblioteca.pedido.IOperacaoCanal;
import biblioteca.pedido.ProcessamentoPedido;
import biblioteca.pedido.ServicoCanalFactory;

public class AtendimentoMediator {

    private static AtendimentoMediator instance = new AtendimentoMediator();

    private AtendimentoMediator() {}

    public static AtendimentoMediator getInstance() {
        return instance;
    }

    public String realizarEmprestimoPresencial(Cliente cliente, AtendenteBalcao atendente, LivroFisico livro) {
        IOperacaoCanal operacao = ServicoCanalFactory.obterOperacao("Emprestimo");
        if (!livro.alugar()) {
            String falha = "Empréstimo recusado: livro '" + livro.getTitulo() + "' indisponível.";
            atendente.registrarAtendimento(falha);
            return falha;
        }
        operacao.executar();
        String resumo = "Empréstimo presencial do livro '" + livro.getTitulo() +
                "' para " + cliente.getNome() + " atendido por " + atendente.getNome();
        atendente.registrarAtendimento(resumo);
        BD.getInstance().registrarTransacao(resumo);
        return resumo;
    }

    public String realizarVendaPresencial(Cliente cliente, AtendenteBalcao atendente,
                                          LivroFisico livro, PagamentoStrategy pagamento) {
        IOperacaoCanal operacao = ServicoCanalFactory.obterOperacao("Venda");
        if (!livro.vender()) {
            String falha = "Venda recusada: livro '" + livro.getTitulo() + "' não está disponível para venda.";
            atendente.registrarAtendimento(falha);
            return falha;
        }
        CaixaLivraria caixa = new CaixaLivraria(livro.getPrecoVenda());
        float valorFinal = caixa.calcularTotal(pagamento);
        cliente.setTotalGasto(cliente.getTotalGasto() + valorFinal);
        operacao.executar();
        String resumo = "Venda presencial do livro '" + livro.getTitulo() +
                "' para " + cliente.getNome() + " por R$ " + valorFinal +
                " (Atendente: " + atendente.getNome() + ")";
        atendente.registrarAtendimento(resumo);
        BD.getInstance().registrarTransacao(resumo);
        return resumo;
    }

    public void registrarInteresseLivro(Cliente cliente, Livro livro) {
        livro.addObserver(cliente);
        BD.getInstance().registrarTransacao(
                "Interesse registrado: " + cliente.getNome() + " aguardando '" + livro.getTitulo() + "'"
        );
    }

    public String processarSolicitacaoCliente(Cliente cliente, AtendenteBalcao atendente,
                                              CanalOperacaoFactory canalFactory, Livro livro,
                                              String tipoOperacao, String solicitacaoEspecial,
                                              PagamentoStrategy pagamento) {
        float descontoAprovado = 0.0f;
        String aprovador = "Padrão";

        if (solicitacaoEspecial != null && !solicitacaoEspecial.trim().isEmpty()) {
            if (atendente == null) {
                throw new IllegalArgumentException("Atendente obrigatório para validar solicitação especial");
            }
            aprovador = atendente.aprovarSolicitacao(solicitacaoEspecial);
            if ("Sem aprovação".equals(aprovador)) {
                String recusa = "Solicitação recusada: '" + solicitacaoEspecial + "' sem alçada de aprovação.";
                atendente.registrarAtendimento(recusa);
                throw new IllegalStateException(recusa);
            }
            descontoAprovado = atendente.obterPercentualDesconto(solicitacaoEspecial);
        }

        ProcessamentoPedido processamento = canalFactory.criarProcessamentoPedido();
        String entrega = processamento.processarPedido(cliente, livro, tipoOperacao, pagamento, descontoAprovado);

        if (atendente != null) {
            String resumo = entrega + " [Aprovação: " + aprovador + "]";
            atendente.registrarAtendimento(resumo);
            return resumo;
        }
        return entrega;
    }

    public String quitarMultaAtraso(Cliente cliente, AtendenteBalcao atendente, Livro livro,
                                    String solicitacaoEspecial, PagamentoStrategy pagamento) {
        double multaBase = livro.calcularMulta();
        if (multaBase <= 0.0) {
            return "Sem multa pendente para '" + livro.getTitulo() + "'";
        }

        float descontoMulta = 0.0f;
        String aprovador = "Padrão";

        if (solicitacaoEspecial != null && !solicitacaoEspecial.trim().isEmpty()) {
            aprovador = atendente.aprovarSolicitacao(solicitacaoEspecial);
            if ("Sem aprovação".equals(aprovador)) {
                throw new IllegalStateException("Solicitação de multa não aprovada");
            }
            descontoMulta = atendente.obterPercentualDesconto(solicitacaoEspecial);
        }

        float valorComDesconto = (float) multaBase * (1.0f - descontoMulta);
        if (valorComDesconto <= 0.0f) {
            livro.setDiasAtraso(0);
            String msg = "Multa isenta por " + aprovador + " para " + cliente.getNome();
            if (atendente != null) {
                atendente.registrarAtendimento(msg);
            }
            BD.getInstance().registrarTransacao(msg);
            return msg;
        }

        CaixaLivraria caixa = new CaixaLivraria(valorComDesconto);
        float valorPago = caixa.calcularTotal(pagamento);
        cliente.setTotalGasto(cliente.getTotalGasto() + valorPago);
        livro.setDiasAtraso(0);
        String msg = "Multa paga por " + cliente.getNome() + ": R$ " + valorPago;
        if (atendente != null) {
            atendente.registrarAtendimento(msg);
        }
        BD.getInstance().registrarTransacao(msg);
        return msg;
    }
}