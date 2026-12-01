package biblioteca;

import biblioteca.acervo.MetadadoCompartilhado;
import biblioteca.livro.LivroDigital;
import biblioteca.livro.LivroFisico;
import biblioteca.livro.estado.LivroEstadoAlugado;
import biblioteca.livro.estado.LivroEstadoCadastrado;
import biblioteca.livro.estado.LivroEstadoDescartado;
import biblioteca.livro.estado.LivroEstadoDisponivel;
import biblioteca.livro.estado.LivroEstadoEmRestauracao;
import biblioteca.livro.estado.LivroEstadoExtraviado;
import biblioteca.livro.estado.LivroEstadoReservado;
import biblioteca.livro.estado.LivroEstadoVendido;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LivroEstadoTest {

    private LivroFisico livroFisico;
    private LivroDigital livroDigital;

    @BeforeEach
    void setUp() {
        MetadadoCompartilhado meta = new MetadadoCompartilhado("Engenharia", "Bookman");
        this.livroFisico = new LivroFisico(1, "Padrões de Projeto", "GoF", 90.0f, 140.0f, meta);
        this.livroDigital = new LivroDigital(2, "Clean Code E-book", "Robert Martin", 60.0f, 90.0f, meta);
    }

    @Test
    void deveNascerCadastradoEPassarParaDisponivel() {
        assertEquals(LivroEstadoCadastrado.getInstance(), livroFisico.getEstado());
        assertTrue(livroFisico.disponibilizar());
        assertEquals(LivroEstadoDisponivel.getInstance(), livroFisico.getEstado());
    }

    @Test
    void devePermitirEmprestimoEDevolucaoLivroFisico() {
        livroFisico.disponibilizar();
        assertTrue(livroFisico.alugar());
        assertEquals(LivroEstadoAlugado.getInstance(), livroFisico.getEstado());
        assertTrue(livroFisico.disponibilizar());
        assertEquals(LivroEstadoDisponivel.getInstance(), livroFisico.getEstado());
    }

    @Test
    void devePermitirVendaApenasQuandoDisponivelOuReservado() {
        assertFalse(livroFisico.vender());

        livroFisico.disponibilizar();
        assertTrue(livroFisico.reservar());
        assertTrue(livroFisico.vender());
        assertEquals(LivroEstadoVendido.getInstance(), livroFisico.getEstado());

        assertFalse(livroFisico.alugar());
        assertFalse(livroFisico.disponibilizar());
    }

    @Test
    void deveGerenciarCicloDeEstadosDoLivroDigital() {
        // Cadastrado não permite vender nem alugar
        assertFalse(livroDigital.vender());
        assertFalse(livroDigital.alugar());

        // Disponível permite alugar (empréstimo de licença) e devolver
        livroDigital.disponibilizar();
        assertFalse(livroDigital.extraviar());
        assertTrue(livroDigital.alugar());
        assertEquals(LivroEstadoAlugado.getInstance(), livroDigital.getEstado());
        assertTrue(livroDigital.disponibilizar());
        assertEquals(LivroEstadoDisponivel.getInstance(), livroDigital.getEstado());

        // Reserva e venda digital levam ao estado Vendido
        assertTrue(livroDigital.reservar());
        assertEquals(LivroEstadoReservado.getInstance(), livroDigital.getEstado());
        assertTrue(livroDigital.vender());
        assertEquals(LivroEstadoVendido.getInstance(), livroDigital.getEstado());
        assertFalse(livroDigital.alugar());
    }

    @Test
    void devePermitirRestauracaoDescarteERecuperacaoDeExtravio() {
        livroFisico.disponibilizar();
        assertTrue(livroFisico.restaurar());
        assertEquals(LivroEstadoEmRestauracao.getInstance(), livroFisico.getEstado());
        assertTrue(livroFisico.descartar());
        assertEquals(LivroEstadoDescartado.getInstance(), livroFisico.getEstado());
        assertFalse(livroFisico.disponibilizar());

        LivroFisico outro = new LivroFisico(3, "Domain-Driven Design", "Eric Evans", 80.0f, 120.0f, null);
        outro.disponibilizar();
        outro.alugar();
        assertTrue(outro.extraviar());
        assertEquals(LivroEstadoExtraviado.getInstance(), outro.getEstado());
        assertTrue(outro.disponibilizar());
        assertEquals(LivroEstadoDisponivel.getInstance(), outro.getEstado());
    }
}
