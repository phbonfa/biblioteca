package biblioteca;

public class OperacaoVenda implements IOperacaoCanal {

    @Override
    public String executar() {
        return "Venda efetivada";
    }

    @Override
    public String cancelar() {
        return "Venda cancelada";
    }
}
