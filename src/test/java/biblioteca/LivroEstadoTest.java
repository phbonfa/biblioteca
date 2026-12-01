package biblioteca;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LivroEstadoTest {

    private LivroFisico livro;

    @BeforeEach
    void setUp() {
        MetadadoCompartilhado meta = MetadadoFactory.getMetadado("Engenharia", "Pearson");
        livro = new LivroFisico(1, "Engenharia de Software", "Sommerville", 100.0f, 150.0f, meta);
    }

    @Test
    void naoDeveAlugarLivroApenasCadastrado() {
        assertFalse(livro.alugar());
        assertEquals(LivroEstadoCadastrado.getInstance(), livro.getEstado());
    }

    @Test
    void deveDisponibilizarEAlugarLivro() {
        assertTrue(livro.disponibilizar());
        assertEquals(LivroEstadoDisponivel.getInstance(), livro.getEstado());

        assertTrue(livro.alugar());
        assertEquals(LivroEstadoAlugado.getInstance(), livro.getEstado());
        assertFalse(livro.alugar());
    }

    @Test
    void deveReservarEVenderLivroDisponivel() {
        livro.disponibilizar();
        assertTrue(livro.reservar());
        assertEquals(LivroEstadoReservado.getInstance(), livro.getEstado());

        assertTrue(livro.vender());
        assertEquals(LivroEstadoVendido.getInstance(), livro.getEstado());
        assertFalse(livro.disponibilizar());
    }

    @Test
    void deveRestaurarEDescartarLivro() {
        livro.disponibilizar();
        assertTrue(livro.restaurar());
        assertEquals(LivroEstadoEmRestauracao.getInstance(), livro.getEstado());

        assertTrue(livro.descartar());
        assertEquals(LivroEstadoDescartado.getInstance(), livro.getEstado());
        assertFalse(livro.disponibilizar());
    }

    @Test
    void deveExtraviarERecuperarLivro() {
        livro.disponibilizar();
        assertTrue(livro.extraviar());
        assertEquals(LivroEstadoExtraviado.getInstance(), livro.getEstado());

        assertTrue(livro.disponibilizar());
        assertEquals(LivroEstadoDisponivel.getInstance(), livro.getEstado());
    }
}
