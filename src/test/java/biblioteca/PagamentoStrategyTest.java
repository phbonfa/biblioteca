package biblioteca;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PagamentoStrategyTest {

    @Test
    void deveCalcularPagamentoComDescontoNoPix() {
        CaixaLivraria caixa = new CaixaLivraria(100.0f);
        assertEquals(95.0f, caixa.calcularTotal(new PagamentoPix()), 0.01f);
    }

    @Test
    void deveCalcularPagamentoComAcrescimoNoCartao() {
        CaixaLivraria caixa = new CaixaLivraria(100.0f);
        assertEquals(102.0f, caixa.calcularTotal(new PagamentoCartao()), 0.01f);
    }

    @Test
    void deveCalcularPagamentoIntegralNoDinheiro() {
        CaixaLivraria caixa = new CaixaLivraria(100.0f);
        assertEquals(100.0f, caixa.calcularTotal(new PagamentoDinheiro()), 0.01f);
    }
}
