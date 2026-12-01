package biblioteca.pagamento;

public class PagamentoPix implements PagamentoStrategy {

    @Override
    public float calcularValorFinal(float valorBase) {
        return valorBase * 0.95f;
    }
}
