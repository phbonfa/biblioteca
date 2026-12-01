package biblioteca;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LivroEstadoTest {

    private Livro livro;

    @BeforeEach
    void setUp() {
        MetadadoCompartilhado meta = new MetadadoCompartilhado("Engenharia", "Bookman");
        this.livro = new Livro(1, "Padrões de Projeto", "GoF", 90.0f, 140.0f, meta) {
            @Override
            public String aceitar(AcervoVisitor visitor) {
                return visitor.visitarLivro(this);
            }
        };
    }

    @Test
    void deveNascerCadastradoEPassarParaDisponivel() {
        assertEquals(LivroEstadoCadastrado.getInstance(), livro.getEstado());
        assertTrue(livro.disponibilizar());
        assertEquals(LivroEstadoDisponivel.getInstance(), livro.getEstado());
    }

    @Test
    void devePermitirEmprestimoEDevolucao() {
        livro.disponibilizar();
        assertTrue(livro.alugar());
        assertEquals(LivroEstadoAlugado.getInstance(), livro.getEstado());
        assertTrue(livro.disponibilizar());
        assertEquals(LivroEstadoDisponivel.getInstance(), livro.getEstado());
    }

    @Test
    void devePermitirVendaApenasQuandoDisponivelOuReservado() {
        assertFalse(livro.vender()); // Cadastrado não vende

        livro.disponibilizar();
        assertTrue(livro.reservar());
        assertTrue(livro.vender()); // Reservado pode vender (reserva física)
        assertEquals(LivroEstadoVendido.getInstance(), livro.getEstado());

        // Estado final bloqueia novas ações
        assertFalse(livro.alugar());
        assertFalse(livro.disponibilizar());
    }

    @Test
    void devePermitirRestauracaoEDescarte() {
        livro.disponibilizar();
        assertTrue(livro.restaurar());
        assertEquals(LivroEstadoEmRestauracao.getInstance(), livro.getEstado());
        assertTrue(livro.descartar());
        assertEquals(LivroEstadoDescartado.getInstance(), livro.getEstado());
        assertFalse(livro.disponibilizar());
    }

    @Test
    void devePermitirRecuperarLivroExtraviado() {
        livro.disponibilizar();
        livro.alugar();
        assertTrue(livro.extraviar());
        assertEquals(LivroEstadoExtraviado.getInstance(), livro.getEstado());
        assertTrue(livro.disponibilizar());
        assertEquals(LivroEstadoDisponivel.getInstance(), livro.getEstado());
    }
}
