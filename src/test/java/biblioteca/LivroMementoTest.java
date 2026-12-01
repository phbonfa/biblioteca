package biblioteca;

import biblioteca.acervo.MetadadoCompartilhado;
import biblioteca.acervo.MetadadoFactory;
import biblioteca.livro.HistoricoLivro;
import biblioteca.livro.LivroFisico;
import biblioteca.livro.estado.LivroEstadoCadastrado;
import biblioteca.livro.estado.LivroEstadoDisponivel;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LivroMementoTest {

    @Test
    void deveSalvarERestaurarEstadosAnterioresDoLivro() {
        MetadadoCompartilhado meta = MetadadoFactory.getMetadado("Tecnologia", "Novatec");
        LivroFisico livro = new LivroFisico(1, "Título Original", "Autor A", 40.0f, 60.0f, meta);
        HistoricoLivro historico = new HistoricoLivro();

        historico.salvar(livro.salvarEstado());

        livro.setTitulo("Título Alterado");
        livro.disponibilizar();
        historico.salvar(livro.salvarEstado());

        livro.setTitulo("Título Errado");

        livro.restaurarEstado(historico.desfazer());
        assertEquals("Título Alterado", livro.getTitulo());
        assertEquals(LivroEstadoDisponivel.getInstance(), livro.getEstado());

        livro.restaurarEstado(historico.desfazer());
        assertEquals("Título Original", livro.getTitulo());
        assertEquals(LivroEstadoCadastrado.getInstance(), livro.getEstado());
    }

    @Test
    void deveRetornarExcecaoQuandoHistoricoEstiverVazio() {
        HistoricoLivro historico = new HistoricoLivro();
        try {
            historico.desfazer();
            fail();
        } catch (IllegalStateException e) {
            assertEquals("Nenhum estado anterior disponível", e.getMessage());
        }
    }
}
