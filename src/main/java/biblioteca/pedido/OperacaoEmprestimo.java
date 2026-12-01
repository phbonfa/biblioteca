package biblioteca.pedido;

public class OperacaoEmprestimo implements IOperacaoCanal {

    @Override
    public String executar() {
        return "Empréstimo efetivado";
    }

    @Override
    public String cancelar() {
        return "Empréstimo cancelado";
    }
}
