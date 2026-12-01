package biblioteca.pagamento;

public class PrecoDolarAdaptee implements IPrecoMoeda {

    private float valorDolar;

    @Override
    public float getValor() {
        return this.valorDolar;
    }

    @Override
    public void setValor(float valor) {
        this.valorDolar = valor;
    }
}
