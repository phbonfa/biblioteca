package biblioteca.pagamento;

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

    @Override
    public float getValorReal() {
        if (this.precoDolar != null) {
            return recuperarValorEmReal();
        }
        return super.getValorReal();
    }

    @Override
    public void setValorReal(float valorReal) {
        super.setValorReal(valorReal);
        if (this.precoDolar != null && this.cotacaoDolar > 0) {
            this.precoDolar.setValor(valorReal / this.cotacaoDolar);
        }
    }

    public float recuperarValorEmReal() {
        float convertido = this.precoDolar.getValor() * this.cotacaoDolar;
        super.setValorReal(convertido);
        return convertido;
    }

    public void salvarValorEmDolar() {
        this.precoDolar.setValor(super.getValorReal() / this.cotacaoDolar);
    }

    @Override
    public MoedaAdapter clone() {
        IPrecoMoeda dolarCopia = null;
        if (this.precoDolar != null) {
            dolarCopia = new PrecoDolarAdaptee();
            dolarCopia.setValor(this.precoDolar.getValor());
        }
        return new MoedaAdapter(dolarCopia, this.cotacaoDolar);
    }
}
