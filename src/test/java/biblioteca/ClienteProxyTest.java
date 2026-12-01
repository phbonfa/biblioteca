package biblioteca;

import biblioteca.atendimento.Bibliotecario;
import biblioteca.cliente.Cliente;
import biblioteca.cliente.ClienteBuilder;
import biblioteca.cliente.ClienteProxy;
import biblioteca.dados.BD;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

class ClienteProxyTest {

    @BeforeEach
    void setUp() {
        BD.getInstance().limparBanco();
        Cliente cliente = new ClienteBuilder()
                .setMatricula(10)
                .setNome("Carlos")
                .setEmail("carlos@ufjf.br")
                .setSaldoDevedor(15.0f)
                .setTotalGasto(120.0f)
                .build();
        BD.getInstance().addCliente(cliente);
    }

    @Test
    void deveRetornarDadosPublicosDoCliente() {
        ClienteProxy proxy = new ClienteProxy(10);
        assertEquals(Arrays.asList("10", "Carlos", "carlos@ufjf.br"), proxy.obterDadosPublicos());
    }

    @Test
    void deveRetornarHistoricoFinanceiroParaBibliotecarioAutorizado() {
        ClienteProxy proxy = new ClienteProxy(10);
        Bibliotecario bibliotecario = new Bibliotecario(1, "Fernanda");
        assertEquals(Arrays.asList(15.0f, 120.0f), proxy.obterHistoricoFinanceiro(bibliotecario));
    }

    @Test
    void deveRetornarExcecaoParaUsuarioNaoAutorizado() {
        try {
            ClienteProxy proxy = new ClienteProxy(10);
            proxy.obterHistoricoFinanceiro(null);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Bibliotecário não autorizado", e.getMessage());
        }
    }
}
