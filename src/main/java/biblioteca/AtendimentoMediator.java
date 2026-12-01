package biblioteca;

public class AtendimentoMediator {

    private static AtendimentoMediator instance = new AtendimentoMediator();

    private AtendimentoMediator() {}

    public static AtendimentoMediator getInstance() {
        return instance;
    }

    public String realizarEmprestimoPresencial(Cliente cliente, AtendenteBalcao atendente, LivroFisico livro) {
        if (!livro.alugar()) {
            String falha = "Empréstimo recusado: livro '" + livro.getTitulo() + "' indisponível.";
            atendente.registrarAtendimento(falha);
            return falha;
        }
        String resumo = "Empréstimo presencial do livro '" + livro.getTitulo() +
                "' para " + cliente.getNome() + " atendido por " + atendente.getNome();
        atendente.registrarAtendimento(resumo);
        BD.getInstance().registrarTransacao(resumo);
        return resumo;
    }

    public String realizarVendaPresencial(Cliente cliente, AtendenteBalcao atendente,
                                          LivroFisico livro, PagamentoStrategy pagamento) {
        if (!livro.vender()) {
            String falha = "Venda recusada: livro '" + livro.getTitulo() + "' não está disponível para venda.";
            atendente.registrarAtendimento(falha);
            return falha;
        }
        float valorFinal = pagamento.calcularValorFinal(livro.getValorReposicao());
        cliente.setTotalGasto(cliente.getTotalGasto() + valorFinal);
        String resumo = "Venda presencial do livro '" + livro.getTitulo() +
                "' para " + cliente.getNome() + " por R$ " + valorFinal +
                " (Atendente: " + atendente.getNome() + ")";
        atendente.registrarAtendimento(resumo);
        BD.getInstance().registrarTransacao(resumo);
        return resumo;
    }
}
