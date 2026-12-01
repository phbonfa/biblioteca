package biblioteca;

import biblioteca.pagamento.IPrecoMoeda;
import biblioteca.pagamento.MoedaAdapter;
import biblioteca.pagamento.PrecoDolarAdaptee;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MoedaAdapterTest {

    @Test
    void deveConverterPrecoDolarParaReal() {
        IPrecoMoeda precoDolar = new PrecoDolarAdaptee();
        precoDolar.setValor(20.0f);

        MoedaAdapter adapter = new MoedaAdapter(precoDolar, 5.20f);
        assertEquals(104.0f, adapter.recuperarValorEmReal(), 0.01f);
    }

    @Test
    void deveConverterPrecoRealParaDolar() {
        IPrecoMoeda precoDolar = new PrecoDolarAdaptee();
        MoedaAdapter adapter = new MoedaAdapter(precoDolar, 5.0f);

        adapter.setValorReal(150.0f);
        adapter.salvarValorEmDolar();

        assertEquals(30.0f, precoDolar.getValor(), 0.01f);
    }
}
