package biblioteca;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BDTest {

    @BeforeEach
    void setUp() {
        BD.getInstance().limparBanco();
    }

    @Test
    void deveRetornarMesmaInstanciaSingleton() {
        BD bd1 = BD.getInstance();
        BD bd2 = BD.getInstance();
        assertSame(bd1, bd2);
    }

    @Test
    void deveArmazenarERecuperarCliente() {
        Cliente cliente = new ClienteBuilder()
                .setMatricula(101)
                .setNome("Ana Silva")
                .setEmail("ana@email.com")
                .build();

        BD.getInstance().addCliente(cliente);

        assertEquals("Ana Silva", BD.getInstance().getCliente(101).getNome());
    }

    @Test
    void deveRegistrarHistoricoDeTransacoes() {
        BD.getInstance().registrarTransacao("Empréstimo livro 1 para cliente 101");
        assertEquals(1, BD.getInstance().getHistoricoTransacoes().size());
        assertEquals("Empréstimo livro 1 para cliente 101", BD.getInstance().getHistoricoTransacoes().get(0));
    }
}
