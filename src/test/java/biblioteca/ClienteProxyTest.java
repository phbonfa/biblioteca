package biblioteca;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

class ClienteProxyTest {

    @BeforeEach
    void setUp() {
        BD.getInstance().limparBanco();
        Cliente cliente = new ClienteBuilder()
                .setMatricula(1)
                .setNome("Mariana")
                .setEmail("mariana@email.com")
                .setSaldoDevedor(15.5f)
                .setTotalGasto(200.0f)
                .build();
        BD.getInstance().addCliente(cliente);
    }

    @Test
    void deveRetornarDadosPublicosCliente() {
        ClienteProxy proxy = new ClienteProxy(1);
        assertEquals(Arrays.asList("1", "Mariana", "mariana@email.com"), proxy.obterDadosPublicos());
    }

    @Test
    void deveRetornarHistoricoFinanceiroParaBibliotecario() {
        Bibliotecario bibliotecario = new Bibliotecario(10, "João");
        ClienteProxy proxy = new ClienteProxy(1);
        assertEquals(Arrays.asList(15.5f, 200.0f), proxy.obterHistoricoFinanceiro(bibliotecario));
    }

    @Test
    void deveRetornarExcecaoUsuarioNaoAutorizado() {
        try {
            ClienteProxy proxy = new ClienteProxy(1);
            proxy.obterHistoricoFinanceiro(null);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Bibliotecário não autorizado", e.getMessage());
        }
    }
}
