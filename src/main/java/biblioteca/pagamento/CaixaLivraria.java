package biblioteca.pagamento;

public class CaixaLivraria {

    private float valorBase;

    public CaixaLivraria(float valorBase) {
        this.valorBase = valorBase;
    }

    public CaixaLivraria(PrecoReal preco) {
        this.valorBase = preco != null ? preco.getValorReal() : 0.0f;
    }

    public float calcularTotal(PagamentoStrategy strategy) {
        return strategy.calcularValorFinal(this.valorBase);
    }
}
