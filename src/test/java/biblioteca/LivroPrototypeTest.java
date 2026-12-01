package biblioteca;

import biblioteca.acervo.MetadadoCompartilhado;
import biblioteca.acervo.MetadadoFactory;
import biblioteca.livro.LivroDigital;
import biblioteca.livro.LivroFisico;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LivroPrototypeTest {

    @Test
    void deveClonarLivroFisicoAlterandoApenasTombamento() throws CloneNotSupportedException {
        MetadadoCompartilhado meta = MetadadoFactory.getMetadado("Ficção Científica", "Aleph");
        LivroFisico exemplarOriginal = new LivroFisico(100, "Neuromancer", "William Gibson", 55.0f, 80.0f, meta, 320);

        LivroFisico exemplarClone = exemplarOriginal.clone();
        exemplarClone.setCodigo(101);

        assertNotSame(exemplarOriginal, exemplarClone);
        assertEquals(100, exemplarOriginal.getCodigo());
        assertEquals(101, exemplarClone.getCodigo());
        assertEquals("Neuromancer", exemplarClone.getTitulo());
        assertEquals("William Gibson", exemplarClone.getAutor());
        assertEquals(320, exemplarClone.getNumeroPaginas());
    }

    @Test
    void deveClonarLivroDigital() throws CloneNotSupportedException {
        MetadadoCompartilhado meta = MetadadoFactory.getMetadado("Literatura", "Domínio Público");
        LivroDigital ebookOriginal = new LivroDigital(200, "Dom Casmurro", "Machado de Assis", 0.0f, 0.0f, meta, "PDF", true);

        LivroDigital ebookClone = ebookOriginal.clone();
        ebookClone.setCodigo(201);

        assertNotSame(ebookOriginal, ebookClone);
        assertEquals(201, ebookClone.getCodigo());
        assertEquals("Dom Casmurro", ebookClone.getTitulo());
        assertEquals("PDF", ebookClone.getFormatoArquivo());
        assertTrue(ebookClone.isDominioPublico());
    }
}
