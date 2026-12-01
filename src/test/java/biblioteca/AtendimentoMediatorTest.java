package biblioteca;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AtendimentoMediatorTest {

    private Cliente cliente;
    private AtendenteBalcao atendente;
    private LivroFisico livro;

    @BeforeEach
    void setUp() {
        BD.getInstance().limparBanco();
        cliente = new ClienteBuilder()
                .setMatricula(1)
                .setNome("Rafael")
                .setEmail("rafael@ufjf.br")
                .build();
        atendente = new AtendenteBalcao("Camila", null);
        MetadadoCompartilhado meta = MetadadoFactory.getMetadado("Engenharia", "Bookman");
        livro = new LivroFisico(100, "Padrões de Projeto", "GoF", 80.0f, 100.0f, meta);
        livro.disponibilizar();
    }

    @Test
    void deveMediarEmprestimoPresencialComSucesso() {
        String resultado = AtendimentoMediator.getInstance()
                .realizarEmprestimoPresencial(cliente, atendente, livro);

        assertEquals("Empréstimo presencial do livro 'Padrões de Projeto' para Rafael atendido por Camila", resultado);
        assertEquals(LivroEstadoAlugado.getInstance(), livro.getEstado());
        assertEquals(resultado, atendente.getUltimoAtendimento());
        assertEquals(1, BD.getInstance().getHistoricoTransacoes().size());
    }

    @Test
    void deveMediarVendaPresencialComPagamentoPix() {
        String resultado = AtendimentoMediator.getInstance()
                .realizarVendaPresencial(cliente, atendente, livro, new PagamentoPix());

        assertEquals("Venda presencial do livro 'Padrões de Projeto' para Rafael por R$ 95.0 (Atendente: Camila)", resultado);
        assertEquals(LivroEstadoVendido.getInstance(), livro.getEstado());
        assertEquals(95.0f, cliente.getTotalGasto(), 0.01f);
    }
}
