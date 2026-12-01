package biblioteca;

import biblioteca.pedido.IOperacaoCanal;
import biblioteca.pedido.ServicoCanalFactory;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ServicoCanalFactoryTest {

    @Test
    void deveRetornarExcecaoParaOperacaoInexistente() {
        try {
            IOperacaoCanal operacao = ServicoCanalFactory.obterOperacao("Doacao");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Operação inexistente", e.getMessage());
        }
    }

    @Test
    void deveExecutarECancelarOperacaoEmprestimo() {
        IOperacaoCanal operacao = ServicoCanalFactory.obterOperacao("Emprestimo");
        assertEquals("Empréstimo efetivado", operacao.executar());
        assertEquals("Empréstimo cancelado", operacao.cancelar());
    }

    @Test
    void deveExecutarECancelarOperacaoVenda() {
        IOperacaoCanal operacao = ServicoCanalFactory.obterOperacao("Venda");
        assertEquals("Venda efetivada", operacao.executar());
        assertEquals("Venda cancelada", operacao.cancelar());
    }
}
