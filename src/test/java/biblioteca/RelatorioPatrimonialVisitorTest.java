package biblioteca;

import biblioteca.acervo.MetadadoCompartilhado;
import biblioteca.acervo.MetadadoFactory;
import biblioteca.acervo.RelatorioPatrimonialVisitor;
import biblioteca.livro.LivroDigital;
import biblioteca.livro.LivroFisico;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RelatorioPatrimonialVisitorTest {

    @Test
    void deveExibirRelatorioPatrimonialLivroFisico() {
        MetadadoCompartilhado meta = MetadadoFactory.getMetadado("Engenharia", "Pearson");
        LivroFisico livroFisico = new LivroFisico(1, "Engenharia de Software", "Sommerville", 100.0f, 150.0f, meta, 720);

        RelatorioPatrimonialVisitor visitor = new RelatorioPatrimonialVisitor();
        String esperado = "LivroFísico{codigo=1, titulo='Engenharia de Software', paginas=720, valorAquisicao=100.0, valorDepreciado=80.0}";

        assertEquals(esperado, visitor.exibir(livroFisico));
        assertEquals(esperado, visitor.visitarLivroFisico(livroFisico));
    }

    @Test
    void deveExibirRelatorioPatrimonialLivroDigital() {
        MetadadoCompartilhado meta = MetadadoFactory.getMetadado("Literatura", "Domínio Público");
        LivroDigital livroDigital = new LivroDigital(2, "Memórias Póstumas", "Machado de Assis", 0.0f, 0.0f, meta, "EPUB", true);

        RelatorioPatrimonialVisitor visitor = new RelatorioPatrimonialVisitor();
        String esperado = "LivroDigital{codigo=2, titulo='Memórias Póstumas', formato='EPUB', dominioPublico=true, valorLicenca=0.0}";

        assertEquals(esperado, visitor.exibir(livroDigital));
        assertEquals(esperado, visitor.visitarLivroDigital(livroDigital));
    }
}
