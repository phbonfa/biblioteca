package biblioteca;

import biblioteca.acervo.MetadadoCompartilhado;
import biblioteca.acervo.MetadadoFactory;
import biblioteca.atendimento.Bibliotecario;
import biblioteca.dados.BD;
import biblioteca.livro.LivroFisico;
import biblioteca.livro.LivroProxy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

class LivroProxyTest {

    @BeforeEach
    void setUp() {
        BD.getInstance().limparBanco();
        MetadadoCompartilhado meta = MetadadoFactory.getMetadado("Computação", "Novatec");
        LivroFisico livro = new LivroFisico(50, "Clean Code", "Robert Martin", 80.0f, 120.0f, meta);
        BD.getInstance().addLivro(livro);
    }

    @Test
    void deveRetornarDadosCatalograficosDoLivro() {
        LivroProxy proxy = new LivroProxy(50);
        assertEquals(Arrays.asList("Clean Code", "Robert Martin", "Computação"), proxy.obterDadosCatalograficos());
    }

    @Test
    void deveRetornarDadosPatrimoniaisParaBibliotecarioAutorizado() {
        LivroProxy proxy = new LivroProxy(50);
        Bibliotecario bibliotecario = new Bibliotecario(2, "Roberto");
        assertEquals(Arrays.asList(80.0f, 120.0f), proxy.obterDadosPatrimoniais(bibliotecario));
    }

    @Test
    void deveRetornarExcecaoParaAcessoPatrimonialNaoAutorizado() {
        try {
            LivroProxy proxy = new LivroProxy(50);
            proxy.obterDadosPatrimoniais(null);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Bibliotecário não autorizado", e.getMessage());
        }
    }
}
