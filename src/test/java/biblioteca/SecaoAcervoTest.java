package biblioteca;

import biblioteca.acervo.MetadadoCompartilhado;
import biblioteca.acervo.MetadadoFactory;
import biblioteca.acervo.SecaoAcervo;
import biblioteca.livro.LivroDigital;
import biblioteca.livro.LivroFisico;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SecaoAcervoTest {

    @Test
    void deveExibirEstruturaHierarquicaDoAcervo() {
        MetadadoCompartilhado meta = MetadadoFactory.getMetadado("Computação", "Novatec");

        SecaoAcervo secaoPrincipal = new SecaoAcervo("Ciências Exatas");
        SecaoAcervo estanteJava = new SecaoAcervo("Estante Engenharia de Software");

        LivroFisico livro1 = new LivroFisico(1, "Clean Architecture", "Robert Martin", 85.0f, 120.0f, meta);
        LivroDigital livro2 = new LivroDigital(2, "Design Patterns", "Gamma et al.", 70.0f, 100.0f, meta);

        estanteJava.addItem(livro1);
        estanteJava.addItem(livro2);
        secaoPrincipal.addItem(estanteJava);

        String esperado = "Seção: Ciências Exatas\n" +
                "Seção: Estante Engenharia de Software\n" +
                "Livro [1]: Clean Architecture - Robert Martin\n" +
                "Livro [2]: Design Patterns - Gamma et al.\n\n";

        assertEquals(esperado, secaoPrincipal.exibirEstrutura());
    }
}
