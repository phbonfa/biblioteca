package biblioteca;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LivroObserverTest {

    @Test
    void deveNotificarClientesInteressadosQuandoLivroFicarDisponivel() {
        MetadadoCompartilhado meta = new MetadadoCompartilhado("Programação", "O'Reilly");
        Livro livro = new Livro(7, "Refactoring", "Martin Fowler", 85.0f, 130.0f, meta) {
            @Override
            public String aceitar(AcervoVisitor visitor) {
                return visitor.visitarLivro(this);
            }
        };

        Cliente cliente1 = new ClienteBuilder().setMatricula(1).setNome("Lucas").build();
        Cliente cliente2 = new ClienteBuilder().setMatricula(2).setNome("Beatriz").build();

        livro.addObserver(cliente1);

        livro.disponibilizar();

        assertEquals("O livro 'Refactoring' está disponível!", cliente1.getUltimaNotificacao());
        assertNull(cliente2.getUltimaNotificacao());
    }
}
