package biblioteca;

public class CaixaLivraria {

    private float valorBase;

    public CaixaLivraria(float valorBase) {
        this.valorBase = valorBase;
    }

    public float calcularTotal(PagamentoStrategy strategy) {
        return strategy.calcularValorFinal(this.valorBase);
    }
}
