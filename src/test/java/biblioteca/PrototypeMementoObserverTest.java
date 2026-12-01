package biblioteca;

import biblioteca.acervo.MetadadoCompartilhado;
import biblioteca.acervo.MetadadoFactory;
import biblioteca.cliente.Cliente;
import biblioteca.cliente.ClienteBuilder;
import biblioteca.dados.BD;
import biblioteca.livro.HistoricoLivro;
import biblioteca.livro.LivroDigital;
import biblioteca.livro.LivroFisico;
import biblioteca.livro.estado.LivroEstadoDisponivel;
import biblioteca.pagamento.IPrecoMoeda;
import biblioteca.pagamento.PrecoDolarAdaptee;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PrototypeMementoObserverTest {

    private MetadadoCompartilhado meta;

    @BeforeEach
    void setUp() {
        BD.getInstance().limparBanco();
        MetadadoFactory.limparPool();
        meta = MetadadoFactory.getMetadado("Computação", "Novatec");
    }

    @Test
    void deveClonarLivroProfundamenteSemCompartilharPrecoNemObservadores() throws CloneNotSupportedException {
        Cliente cliente = new ClienteBuilder()
                .setMatricula(1)
                .setNome("Ana")
                .setEmail("ana@ufjf.br")
                .build();

        LivroFisico original = new LivroFisico(10, "Arquitetura Limpa", "Robert Martin", 80.0f, 120.0f, meta);
        original.addObserver(cliente);

        LivroFisico copia = original.clone();
        copia.setCodigo(11);
        copia.setValorReposicao(200.0f);

        assertEquals(120.0f, original.getValorReposicao(), 0.01f);
        assertEquals(200.0f, copia.getValorReposicao(), 0.01f);

        assertEquals(1, original.countObservers());
        assertEquals(0, copia.countObservers());
    }

    @Test
    void deveClonarLivroImportadoEmDolarSemCompartilharAdaptee() throws CloneNotSupportedException {
        LivroDigital original = new LivroDigital(20, "DDD", "Eric Evans", 100.0f, 0.0f, meta);
        IPrecoMoeda dolar = new PrecoDolarAdaptee();
        dolar.setValor(30.0f);
        original.definirPrecoEmDolar(dolar, 5.0f);

        LivroDigital copia = original.clone();
        copia.setValorReposicao(250.0f);

        assertEquals(150.0f, original.getValorReposicao(), 0.01f);
        assertEquals(250.0f, copia.getValorReposicao(), 0.01f);
    }

    @Test
    void deveSalvarERestaurarEstadoCompletoViaMemento() {
        LivroFisico livro = new LivroFisico(30, "Refactoring", "Martin Fowler", 90.0f, 130.0f, meta);
        livro.disponibilizar();
        HistoricoLivro historico = new HistoricoLivro();
        historico.salvar(livro.salvarEstado());

        livro.setTitulo("Título Errado");
        livro.setValorReposicao(999.0f);
        livro.alugar();

        livro.restaurarEstado(historico.desfazer());

        assertEquals("Refactoring", livro.getTitulo());
        assertEquals(130.0f, livro.getValorReposicao(), 0.01f);
        assertEquals(LivroEstadoDisponivel.getInstance(), livro.getEstado());
    }

    @Test
    void deveLancarExcecaoAoDesfazerHistoricoVazio() {
        HistoricoLivro historico = new HistoricoLivro();
        assertThrows(IllegalStateException.class, historico::desfazer);
    }

    @Test
    void deveNotificarObserverApenasQuandoDisponivelERespeitarDeleteObserver() {
        Cliente c1 = new ClienteBuilder().setMatricula(1).setNome("Carlos").setEmail("carlos@ufjf.br").build();
        Cliente c2 = new ClienteBuilder().setMatricula(2).setNome("Beatriz").setEmail("bia@ufjf.br").build();

        LivroFisico livro = new LivroFisico(40, "Java Efetivo", "Joshua Bloch", 70.0f, 100.0f, meta);
        livro.addObserver(c1);
        livro.addObserver(c2);

        livro.reservar();
        assertNull(c1.getUltimaNotificacao());

        livro.deleteObserver(c2);
        livro.disponibilizar();
        assertEquals("O livro 'Java Efetivo' está disponível!", c1.getUltimaNotificacao());
        assertNull(c2.getUltimaNotificacao());
    }
}
