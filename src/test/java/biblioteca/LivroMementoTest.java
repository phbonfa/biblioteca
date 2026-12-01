package biblioteca;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LivroMementoTest {

    private Livro livro;
    private HistoricoLivro historico;

    @BeforeEach
    void setUp() {
        MetadadoCompartilhado meta = new MetadadoCompartilhado("Ficção", "Rocco");
        this.livro = new Livro(5, "Duna", "Frank Herbert", 60.0f, 95.0f, meta) {
            @Override
            public String aceitar(AcervoVisitor visitor) {
                return visitor.visitarLivro(this);
            }
        };
        this.historico = new HistoricoLivro();
    }

    @Test
    void deveDesfazerVendaAcidentalRestaurandoEstadoAnterior() {
        livro.disponibilizar();
        historico.salvar(livro.salvarEstado());

        // Venda realizada por engano
        livro.vender();
        livro.setTitulo("Duna (Alterado)");
        assertEquals(LivroEstadoVendido.getInstance(), livro.getEstado());

        // Restaura via Memento
        livro.restaurarEstado(historico.desfazer());
        assertEquals(LivroEstadoDisponivel.getInstance(), livro.getEstado());
        assertEquals("Duna", livro.getTitulo());
    }

    @Test
    void deveLancarExcecaoAoDesfazerHistoricoVazio() {
        try {
            historico.desfazer();
            fail();
        } catch (IllegalStateException e) {
            assertEquals("Nenhum estado anterior disponível", e.getMessage());
        }
    }
}
