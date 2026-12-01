package biblioteca;

import biblioteca.pagamento.CaixaLivraria;
import biblioteca.pagamento.IPrecoMoeda;
import biblioteca.pagamento.MoedaAdapter;
import biblioteca.pagamento.PagamentoCartao;
import biblioteca.pagamento.PagamentoDinheiro;
import biblioteca.pagamento.PagamentoPix;
import biblioteca.pagamento.PrecoDolarAdaptee;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PagamentoStrategyTest {

    @Test
    void deveCalcularPagamentoComPixDesconto5PorCento() {
        CaixaLivraria caixa = new CaixaLivraria(100.0f);
        assertEquals(95.0f, caixa.calcularTotal(new PagamentoPix()), 0.01f);
    }

    @Test
    void deveCalcularPagamentoComCartaoAcrescimo2PorCento() {
        CaixaLivraria caixa = new CaixaLivraria(100.0f);
        assertEquals(102.0f, caixa.calcularTotal(new PagamentoCartao()), 0.01f);
    }

    @Test
    void deveCalcularPagamentoEmDinheiroValorIntegral() {
        CaixaLivraria caixa = new CaixaLivraria(100.0f);
        assertEquals(100.0f, caixa.calcularTotal(new PagamentoDinheiro()), 0.01f);
    }

    @Test
    void deveCalcularPagamentoAPartirDeMoedaAdapter() {
        IPrecoMoeda precoDolar = new PrecoDolarAdaptee();
        precoDolar.setValor(20.0f);
        MoedaAdapter adapter = new MoedaAdapter(precoDolar, 5.0f); // R$ 100.00

        CaixaLivraria caixa = new CaixaLivraria(adapter);
        assertEquals(95.0f, caixa.calcularTotal(new PagamentoPix()), 0.01f);
    }
}
