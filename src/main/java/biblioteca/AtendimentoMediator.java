package biblioteca;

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
}
