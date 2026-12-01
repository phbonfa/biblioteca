package biblioteca;

import biblioteca.acervo.MetadadoCompartilhado;
import biblioteca.acervo.MetadadoFactory;
import biblioteca.livro.Livro;
import biblioteca.livro.LivroDigital;
import biblioteca.livro.LivroFisico;
import biblioteca.pedido.CanalOnlineFactory;
import biblioteca.pedido.CanalOperacaoFactory;
import biblioteca.pedido.CanalPresencialFactory;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CanalOperacaoFactoryTest {

    @Test
    void deveCriarLivroFisicoPelaFabricaPresencial() {
        MetadadoCompartilhado meta = MetadadoFactory.getMetadado("Direito", "Saraiva");
        CanalOperacaoFactory factory = new CanalPresencialFactory();

        Livro livro = factory.criarLivro(10, "Direito Constitucional", "Pedro Lenza", 150.0f, 220.0f, meta);

        assertTrue(livro instanceof LivroFisico);
        assertEquals("Direito Constitucional", livro.getTitulo());
    }

    @Test
    void deveCriarLivroDigitalPelaFabricaOnline() {
        MetadadoCompartilhado meta = MetadadoFactory.getMetadado("Tecnologia", "Casa do Código");
        CanalOperacaoFactory factory = new CanalOnlineFactory();

        Livro livro = factory.criarLivro(20, "Java Efetivo", "Joshua Bloch", 65.0f, 90.0f, meta);

        assertTrue(livro instanceof LivroDigital);
        assertEquals("Java Efetivo", livro.getTitulo());
    }
}
