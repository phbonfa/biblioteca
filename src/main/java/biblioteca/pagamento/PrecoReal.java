package biblioteca.pagamento;

public class PrecoReal implements Cloneable {

    private float valorReal;

    public PrecoReal() {
    }

    public PrecoReal(float valorReal) {
        this.valorReal = valorReal;
    }

    public float getValorReal() {
        return valorReal;
    }

    public void setValorReal(float valorReal) {
        this.valorReal = valorReal;
    }

    @Override
    public PrecoReal clone() {
        try {
            return (PrecoReal) super.clone();
        } catch (CloneNotSupportedException e) {
            return new PrecoReal(this.valorReal);
        }
    }
}
