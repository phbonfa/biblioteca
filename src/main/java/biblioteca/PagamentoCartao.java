package biblioteca;

public class PagamentoCartao implements PagamentoStrategy {

    @Override
    public float calcularValorFinal(float valorBase) {
        return valorBase * 1.02f; // 2% de taxa no cartão
    }
}
