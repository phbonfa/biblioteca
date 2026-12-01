package biblioteca;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

class LivroProxyTest {

    private Livro criarLivroExemplo(int codigo) {
        MetadadoCompartilhado meta = new MetadadoCompartilhado("Computação", "Alta Books");
        return new Livro(codigo, "Clean Code", "Robert Martin", 80.0f, 120.0f, meta) {
            @Override
            public String aceitar(AcervoVisitor visitor) {
                return visitor.visitarLivro(this);
            }
        };
    }

    @BeforeEach
    void setUp() {
        BD.getInstance().limparBanco();
        BD.getInstance().addLivro(criarLivroExemplo(10));
    }

    @Test
    void deveRetornarDadosCatalograficosPublicos() {
        LivroProxy proxy = new LivroProxy(10);
        assertEquals(Arrays.asList("Clean Code", "Robert Martin", "Computação"), proxy.obterDadosCatalograficos());
    }

    @Test
    void deveRetornarDadosPatrimoniaisParaBibliotecario() {
        Bibliotecario bibliotecario = new Bibliotecario(1, "Fernanda");
        LivroProxy proxy = new LivroProxy(10);
        assertEquals(Arrays.asList(80.0f, 120.0f), proxy.obterDadosPatrimoniais(bibliotecario));
    }

    @Test
    void deveRetornarExcecaoAcessoPatrimonialNaoAutorizado() {
        try {
            LivroProxy proxy = new LivroProxy(10);
            proxy.obterDadosPatrimoniais(null);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Bibliotecário não autorizado", e.getMessage());
        }
    }
}
