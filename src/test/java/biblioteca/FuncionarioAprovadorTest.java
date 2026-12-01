package biblioteca;

import biblioteca.atendimento.AtendenteBalcao;
import biblioteca.atendimento.Bibliotecario;
import biblioteca.atendimento.DiretorBiblioteca;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FuncionarioAprovadorTest {

    private DiretorBiblioteca diretor;
    private Bibliotecario bibliotecario;
    private AtendenteBalcao atendente;

    @BeforeEach
    void setUp() {
        diretor = new DiretorBiblioteca("Dr. Henrique", null);
        bibliotecario = new Bibliotecario(10, "Mariana", diretor);
        atendente = new AtendenteBalcao("Lucas", bibliotecario);
    }

    @Test
    void deveRetornarAtendenteParaDescontoSimples() {
        assertEquals("Atendente de Balcão", atendente.aprovarSolicitacao("Desconto Simples"));
    }

    @Test
    void deveRetornarBibliotecarioParaEmprestimoObraRara() {
        assertEquals("Bibliotecário", atendente.aprovarSolicitacao("Empréstimo Obra Rara"));
    }

    @Test
    void deveRetornarDiretorParaIsencaoMultaTotal() {
        assertEquals("Diretor da Biblioteca", atendente.aprovarSolicitacao("Isenção Multa Total"));
    }

    @Test
    void deveRetornarSemAprovacaoParaSolicitacaoDesconhecida() {
        assertEquals("Sem aprovação", atendente.aprovarSolicitacao("Doação Externa"));
    }
}
