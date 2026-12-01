package biblioteca;

import biblioteca.acervo.ExportadorCatalogoVisitor;
import biblioteca.acervo.Inventario;
import biblioteca.acervo.MetadadoCompartilhado;
import biblioteca.acervo.MetadadoFactory;
import biblioteca.acervo.RelatorioPatrimonialVisitor;
import biblioteca.acervo.SecaoAcervo;
import biblioteca.livro.LivroDigital;
import biblioteca.livro.LivroFisico;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CompositeIteratorVisitorTest {

    private SecaoAcervo bibliotecaCentral;
    private LivroFisico livro1;
    private LivroDigital livro2;
    private LivroFisico livro3;

    @BeforeEach
    void setUp() {
        MetadadoCompartilhado meta = MetadadoFactory.getMetadado("Engenharia", "Bookman");
        bibliotecaCentral = new SecaoAcervo("Biblioteca Central");
        SecaoAcervo secaoComputacao = new SecaoAcervo("Computação");
        SecaoAcervo subsecaoArquitetura = new SecaoAcervo("Arquitetura");

        livro1 = new LivroFisico(1, "Código Limpo", "Robert Martin", 100.0f, 120.0f, meta, 420);
        livro1.disponibilizar();

        livro2 = new LivroDigital(2, "Padrões de Projeto", "GoF", 80.0f, 100.0f, meta, "EPUB", true);
        livro2.disponibilizar();

        livro3 = new LivroFisico(3, "Algoritmos", "Cormen", 200.0f, 250.0f, meta, 900);

        subsecaoArquitetura.addItem(livro2);
        secaoComputacao.addItem(livro1);
        secaoComputacao.addItem(subsecaoArquitetura);
        bibliotecaCentral.addItem(secaoComputacao);
        bibliotecaCentral.addItem(livro3);
    }

    @Test
    void devePercorrerArvoreCompositeEmProfundidadeComIterator() {
        Inventario inventario = new Inventario(bibliotecaCentral);

        assertEquals(3, inventario.contarTotalLivros());
        assertEquals(2, inventario.contarLivrosDisponiveis());
        assertEquals(1, inventario.listarLivrosDigitaisDisponiveis().size());
        assertEquals("Padrões de Projeto", inventario.listarLivrosDigitaisDisponiveis().get(0).getTitulo());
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

    @Test
    void deveGerarRelatorioPatrimonialEExportarCatalogoComDoisVisitors() {
        RelatorioPatrimonialVisitor relatorioVisitor = new RelatorioPatrimonialVisitor();
        String relatorio = relatorioVisitor.exibir(bibliotecaCentral);

        assertTrue(relatorio.contains("[Patrimônio Seção: Biblioteca Central]"));
        assertTrue(relatorio.contains("valorDepreciado=80.0"));
        assertTrue(relatorio.contains("LivroDigital{codigo=2, titulo='Padrões de Projeto', formato='EPUB', dominioPublico=true, valorLicenca=80.0}"));

        ExportadorCatalogoVisitor exportador = new ExportadorCatalogoVisitor();
        String xml = exportador.exportar(bibliotecaCentral);

        assertTrue(xml.contains("<secao nome=\"Biblioteca Central\">"));
        assertTrue(xml.contains("<livro tipo=\"fisico\" codigo=\"1\""));
        assertTrue(xml.contains("<livro tipo=\"digital\" codigo=\"2\""));
    }
}
