package biblioteca;

import biblioteca.acervo.MetadadoCompartilhado;
import biblioteca.acervo.MetadadoFactory;
import biblioteca.cliente.Cliente;
import biblioteca.cliente.ClienteBuilder;
import biblioteca.dados.BD;
import biblioteca.livro.LivroDigital;
import biblioteca.livro.estado.LivroEstadoReservado;
import biblioteca.livro.estado.LivroEstadoVendido;
import biblioteca.pagamento.IPrecoMoeda;
import biblioteca.pagamento.PagamentoPix;
import biblioteca.pagamento.PrecoDolarAdaptee;
import biblioteca.pedido.CanalOnlineFactory;
import biblioteca.pedido.CanalOperacaoFactory;
import biblioteca.pedido.OperacaoReserva;
import biblioteca.pedido.OperacaoVenda;
import biblioteca.pedido.PedidoOnlineDigital;
import biblioteca.pedido.ProcessamentoPedido;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CompraOnlineDolarTest {

    private Cliente cliente;
    private MetadadoCompartilhado meta;

    @BeforeEach
    void setUp() {
        BD.getInstance().limparBanco();
        cliente = new ClienteBuilder()
                .setMatricula(2026)
                .setNome("Lucas")
                .setEmail("lucas@ufjf.br")
                .build();
        meta = MetadadoFactory.getMetadado("Engenharia de Software", "Addison-Wesley");
    }

    @Test
    void deveRealizarCompraOnlineEmDolarComAdapterFactoryTemplateEStrategy() {
        // Abstract Factory cria livro digital para canal online
        CanalOperacaoFactory canalOnline = new CanalOnlineFactory();
        LivroDigital ebook = (LivroDigital) canalOnline.criarLivro(
                10, "Design Patterns", "GoF", 100.0f, 0.0f, meta
        );
        ebook.setDominioPublico(false);
        ebook.disponibilizar();

        // Adapter converte preço internacional em dólar (US$ 25.00 a R$ 5.00 = R$ 125.00)
        IPrecoMoeda precoDolar = new PrecoDolarAdaptee();
        precoDolar.setValor(25.0f);
        ebook.definirPrecoEmDolar(precoDolar, 5.0f);

        // Template Method + Factory Method + Strategy (Pix com 5% de desconto -> R$ 118.75)
        ProcessamentoPedido pedidoOnline = new PedidoOnlineDigital();
        String entrega = pedidoOnline.processarPedido(cliente, ebook, "Venda", new PagamentoPix());

        assertEquals("Link digital enviado para lucas@ufjf.br: 'Design Patterns'", entrega);
        assertEquals(LivroEstadoVendido.getInstance(), ebook.getEstado());
        assertTrue(pedidoOnline.getOperacaoCanal() instanceof OperacaoVenda);
        assertEquals(118.75f, cliente.getTotalGasto(), 0.01f);
        assertEquals(1, BD.getInstance().getHistoricoTransacoes().size());
        assertTrue(BD.getInstance().getHistoricoTransacoes().get(0).startsWith("Venda efetivada | "));
    }

    @Test
    void deveRealizarReservaOnlineViaFactoryMethodETemplateMethod() {
        LivroDigital ebook = new LivroDigital(11, "Clean Architecture", "Robert Martin", 80.0f, 120.0f, meta);
        ebook.disponibilizar();

        ProcessamentoPedido pedidoOnline = new PedidoOnlineDigital();
        String entrega = pedidoOnline.processarPedido(cliente, ebook, "Reserva", null);

        assertEquals("Link digital enviado para lucas@ufjf.br: 'Clean Architecture'", entrega);
        assertEquals(LivroEstadoReservado.getInstance(), ebook.getEstado());
        assertTrue(pedidoOnline.getOperacaoCanal() instanceof OperacaoReserva);
        assertEquals(0.0f, cliente.getTotalGasto(), 0.01f);
    }
}
