package biblioteca;

import biblioteca.acervo.MetadadoCompartilhado;
import biblioteca.acervo.MetadadoFactory;
import biblioteca.cliente.Cliente;
import biblioteca.cliente.ClienteBuilder;
import biblioteca.livro.LivroFisico;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LivroObserverTest {

    @Test
    void deveNotificarClientesObservadoresQuandoLivroFicarDisponivel() {
        MetadadoCompartilhado meta = MetadadoFactory.getMetadado("Fantasia", "HarperCollins");
        LivroFisico livro = new LivroFisico(10, "O Hobbit", "Tolkien", 50.0f, 80.0f, meta);

        Cliente cliente1 = new ClienteBuilder().setMatricula(1).setNome("Pedro").setEmail("pedro@ufjf.br").build();
        Cliente cliente2 = new ClienteBuilder().setMatricula(2).setNome("Lucas").setEmail("lucas@ufjf.br").build();

        livro.addObserver(cliente1);
        livro.disponibilizar();

        assertEquals("O livro 'O Hobbit' está disponível!", cliente1.getUltimaNotificacao());
        assertNull(cliente2.getUltimaNotificacao());
    }
}
