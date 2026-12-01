package biblioteca;

import biblioteca.acervo.MetadadoCompartilhado;
import biblioteca.acervo.MetadadoFactory;
import biblioteca.cliente.Cliente;
import biblioteca.cliente.ClienteBuilder;
import biblioteca.dados.BD;
import biblioteca.livro.LivroDigital;
import biblioteca.livro.LivroFisico;
import biblioteca.livro.estado.LivroEstadoAlugado;
import biblioteca.livro.estado.LivroEstadoVendido;
import biblioteca.pedido.PedidoOnlineDigital;
import biblioteca.pedido.PedidoPresencialFisico;
import biblioteca.pedido.ProcessamentoPedido;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProcessamentoPedidoTest {

    private Cliente cliente;
    private MetadadoCompartilhado meta;

    @BeforeEach
    void setUp() {
        BD.getInstance().limparBanco();
        cliente = new ClienteBuilder()
                .setMatricula(50)
                .setNome("Juliana")
                .setEmail("juliana@ufjf.br")
                .build();
        meta = MetadadoFactory.getMetadado("Literatura", "Ática");
    }

    @Test
    void deveProcessarVendaPresencialLivroFisico() {
        LivroFisico fisico = new LivroFisico(1, "Capitães da Areia", "Jorge Amado", 30.0f, 50.0f, meta);
        fisico.disponibilizar();

        ProcessamentoPedido pedido = new PedidoPresencialFisico();
        String entrega = pedido.processarPedido(cliente, fisico, true);

        assertEquals("Entrega física no balcão: 'Capitães da Areia' para Juliana", entrega);
        assertEquals(LivroEstadoVendido.getInstance(), fisico.getEstado());
    }

    @Test
    void deveRecusarLivroDigitalNoCanalPresencial() {
        LivroDigital digital = new LivroDigital(2, "Dom Casmurro", "Machado de Assis", 0.0f, 0.0f, meta);
        digital.disponibilizar();

        try {
            ProcessamentoPedido pedido = new PedidoPresencialFisico();
            pedido.processarPedido(cliente, digital, false);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Canal presencial aceita apenas livros físicos", e.getMessage());
        }
    }

    @Test
    void deveProcessarEmprestimoOnlineEbookDominioPublico() {
        LivroDigital digital = new LivroDigital(3, "O Cortiço", "Aluísio Azevedo", 0.0f, 0.0f, meta, "EPUB", true);
        digital.disponibilizar();

        ProcessamentoPedido pedido = new PedidoOnlineDigital();
        String entrega = pedido.processarPedido(cliente, digital, false);

        assertEquals("Link digital enviado para juliana@ufjf.br: 'O Cortiço'", entrega);
        assertEquals(LivroEstadoAlugado.getInstance(), digital.getEstado());
    }

    @Test
    void deveRecusarEmprestimoOnlineEbookComDireitosAutorais() {
        LivroDigital digitalPrivado = new LivroDigital(4, "Código Limpo", "Robert Martin", 70.0f, 90.0f, meta, "PDF", false);
        digitalPrivado.disponibilizar();

        try {
            ProcessamentoPedido pedido = new PedidoOnlineDigital();
            pedido.processarPedido(cliente, digitalPrivado, false);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Empréstimo online permitido apenas para obras em domínio público", e.getMessage());
        }
    }
}
