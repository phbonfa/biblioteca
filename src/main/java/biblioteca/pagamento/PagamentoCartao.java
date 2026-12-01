package biblioteca.pagamento;

public class PagamentoCartao implements PagamentoStrategy {

    @Override
    public float calcularValorFinal(float valorBase) {
        return valorBase * 1.02f;
    }
}
