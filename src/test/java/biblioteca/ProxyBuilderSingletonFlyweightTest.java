package biblioteca;

import biblioteca.acervo.MetadadoCompartilhado;
import biblioteca.acervo.MetadadoFactory;
import biblioteca.atendimento.AtendimentoMediator;
import biblioteca.atendimento.Bibliotecario;
import biblioteca.cliente.Cliente;
import biblioteca.cliente.ClienteBuilder;
import biblioteca.cliente.ClienteProxy;
import biblioteca.dados.BD;
import biblioteca.livro.LivroProxy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

class ProxyBuilderSingletonFlyweightTest {

    @BeforeEach
    void setUp() {
        BD.getInstance().limparBanco();
        MetadadoFactory.limparPool();
    }

    @Test
    void deveGarantirInstanciaUnicaSingleton() {
        assertSame(BD.getInstance(), BD.getInstance());
        assertSame(AtendimentoMediator.getInstance(), AtendimentoMediator.getInstance());
    }

    @Test
    void deveReutilizarMetadadoViaFlyweight() {
        MetadadoCompartilhado m1 = MetadadoFactory.getMetadado("Ficção", "Rocco");
        MetadadoCompartilhado m2 = MetadadoFactory.getMetadado("Ficção", "Rocco");
        assertSame(m1, m2);
        assertEquals(1, MetadadoFactory.getTotalMetadados());
    }

    @Test
    void deveValidarCamposObrigatoriosNoClienteBuilder() {
        assertThrows(IllegalArgumentException.class, () ->
                new ClienteBuilder().setMatricula(0).setNome("Ana").setEmail("ana@ufjf.br").build());
        assertThrows(IllegalArgumentException.class, () ->
                new ClienteBuilder().setMatricula(1).setNome("").setEmail("ana@ufjf.br").build());
        assertThrows(IllegalArgumentException.class, () ->
                new ClienteBuilder().setMatricula(1).setNome("Ana").setEmail("emailinvalido").build());
    }

    @Test
    void deveCarregarSobDemandaEProtegerDadosSensiveisNoClienteProxy() {
        Cliente cliente = new ClienteBuilder()
                .setMatricula(100)
                .setNome("Mariana")
                .setEmail("mariana@ufjf.br")
                .setSaldoDevedor(15.0f)
                .setTotalGasto(200.0f)
                .build();
        BD.getInstance().addCliente(cliente);

        ClienteProxy proxy = new ClienteProxy(100);
        assertFalse(proxy.isCarregado());

        assertEquals(Arrays.asList("100", "Mariana", "mariana@ufjf.br"), proxy.obterDadosPublicos());
        assertTrue(proxy.isCarregado());

        assertThrows(IllegalArgumentException.class, () -> proxy.obterHistoricoFinanceiro(null));

        Bibliotecario bib = new Bibliotecario(55, "João");
        assertEquals(Arrays.asList(15.0f, 200.0f), proxy.obterHistoricoFinanceiro(bib));
    }

    @Test
    void deveLancarExcecaoParaRegistroInexistenteNoProxy() {
        ClienteProxy clienteInexistente = new ClienteProxy(999);
        assertThrows(IllegalArgumentException.class, clienteInexistente::obterDadosPublicos);

        LivroProxy livroInexistente = new LivroProxy(999);
        assertThrows(IllegalArgumentException.class, livroInexistente::obterDadosCatalograficos);
    }
}
