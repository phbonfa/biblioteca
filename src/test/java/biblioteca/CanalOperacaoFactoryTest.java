package biblioteca;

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
