package biblioteca;

public class PagamentoDinheiro implements PagamentoStrategy {

    @Override
    public float calcularValorFinal(float valorBase) {
        return valorBase;
    }
}
