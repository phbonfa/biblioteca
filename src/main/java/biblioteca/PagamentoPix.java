package biblioteca;

public class PagamentoPix implements PagamentoStrategy {

    @Override
    public float calcularValorFinal(float valorBase) {
        return valorBase * 0.95f; // 5% de desconto no Pix
    }
}
