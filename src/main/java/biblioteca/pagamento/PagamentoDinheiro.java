package biblioteca.pagamento;

public class PagamentoDinheiro implements PagamentoStrategy {

    @Override
    public float calcularValorFinal(float valorBase) {
        return valorBase;
    }
}
