package biblioteca;

public class MoedaAdapter extends PrecoReal {

    private IPrecoMoeda precoDolar;
    private float cotacaoDolar;

    public MoedaAdapter(IPrecoMoeda precoDolar, float cotacaoDolar) {
        this.precoDolar = precoDolar;
        this.cotacaoDolar = cotacaoDolar;
        if (this.precoDolar != null) {
            this.recuperarValorEmReal();
        }
    }

    public MoedaAdapter(IPrecoMoeda precoDolar) {
        this(precoDolar, 5.0f);
    }

    public float recuperarValorEmReal() {
        this.setValorReal(this.precoDolar.getValor() * this.cotacaoDolar);
        return this.getValorReal();
    }

    public void salvarValorEmDolar() {
        this.precoDolar.setValor(this.getValorReal() / this.cotacaoDolar);
    }
}
