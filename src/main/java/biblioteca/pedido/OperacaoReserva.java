package biblioteca.pedido;

public class OperacaoReserva implements IOperacaoCanal {

    @Override
    public String executar() {
        return "Reserva efetivada";
    }

    @Override
    public String cancelar() {
        return "Reserva cancelada";
    }
}
