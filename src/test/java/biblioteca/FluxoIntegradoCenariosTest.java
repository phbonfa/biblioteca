package biblioteca;

import biblioteca.acervo.MetadadoCompartilhado;
import biblioteca.acervo.MetadadoFactory;
import biblioteca.atendimento.AtendenteBalcao;
import biblioteca.atendimento.AtendimentoMediator;
import biblioteca.atendimento.Bibliotecario;
import biblioteca.atendimento.DiretorBiblioteca;
import biblioteca.cliente.Cliente;
import biblioteca.cliente.ClienteBuilder;
import biblioteca.dados.BD;
import biblioteca.livro.LivroDigital;
import biblioteca.livro.LivroFisico;
import biblioteca.livro.estado.LivroEstadoAlugado;
import biblioteca.livro.estado.LivroEstadoDisponivel;
import biblioteca.livro.estado.LivroEstadoReservado;
import biblioteca.livro.estado.LivroEstadoVendido;
import biblioteca.pagamento.IPrecoMoeda;
import biblioteca.pagamento.PagamentoCartao;
import biblioteca.pagamento.PagamentoDinheiro;
import biblioteca.pagamento.PagamentoPix;
import biblioteca.pagamento.PrecoDolarAdaptee;
import biblioteca.pedido.CanalOnlineFactory;
import biblioteca.pedido.CanalOperacaoFactory;
import biblioteca.pedido.CanalPresencialFactory;
import biblioteca.pedido.OperacaoVenda;
import biblioteca.pedido.ProcessamentoPedido;
import biblioteca.pedido.ServicoCanalFactory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FluxoIntegradoCenariosTest {

    private Cliente cliente;
    private AtendenteBalcao atendente;
    private Bibliotecario bibliotecario;
    private DiretorBiblioteca diretor;
    private MetadadoCompartilhado meta;

    @BeforeEach
    void setUp() {
        BD.getInstance().limparBanco();
        MetadadoFactory.limparPool();

        diretor = new DiretorBiblioteca("Dr. Henrique", null);
        bibliotecario = new Bibliotecario(10, "Mariana", diretor);
        atendente = new AtendenteBalcao("Lucas", bibliotecario);

        cliente = new ClienteBuilder()
                .setMatricula(2026)
                .setNome("Rafael")
                .setEmail("rafael@ufjf.br")
                .build();
        meta = MetadadoFactory.getMetadado("Engenharia de Software", "Addison-Wesley");
    }

    @Test
    void deveRealizarCompraOnlineEmDolarComAbstractFactoryAdapterTemplateFactoryEStrategy() {
        CanalOperacaoFactory canalOnline = new CanalOnlineFactory();
        LivroDigital ebook = (LivroDigital) canalOnline.criarLivro(
                10, "Design Patterns", "GoF", 100.0f, 0.0f, meta
        );
        ebook.setDominioPublico(false);
        ebook.disponibilizar();

        IPrecoMoeda precoDolar = new PrecoDolarAdaptee();
        precoDolar.setValor(25.0f);
        ebook.definirPrecoEmDolar(precoDolar, 5.0f);

        // Alteração dinâmica no dólar reflete automaticamente via Adapter
        precoDolar.setValor(30.0f); // R$ 150.00
        assertEquals(150.0f, ebook.getValorReposicao(), 0.01f);

        // Template Method + Factory Method + Strategy (Pix 5% desconto -> R$ 142.50)
        ProcessamentoPedido pedidoOnline = canalOnline.criarProcessamentoPedido();
        String entrega = pedidoOnline.processarPedido(cliente, ebook, "Venda", new PagamentoPix());

        assertEquals("Link digital enviado para rafael@ufjf.br: 'Design Patterns'", entrega);
        assertEquals(LivroEstadoVendido.getInstance(), ebook.getEstado());
        assertTrue(pedidoOnline.getOperacaoCanal() instanceof OperacaoVenda);
        assertEquals(142.50f, cliente.getTotalGasto(), 0.01f);
    }

    @Test
    void devePermitirEmprestimoOnlineEmDominioPublicoERecusarProtegido() {
        CanalOperacaoFactory canalOnline = new CanalOnlineFactory();
        ProcessamentoPedido pedidoOnline = canalOnline.criarProcessamentoPedido();

        LivroDigital dominioPublico = (LivroDigital) canalOnline.criarLivro(
                12, "Dom Casmurro", "Machado de Assis", 0.0f, 0.0f, meta
        );
        dominioPublico.setDominioPublico(true);
        dominioPublico.disponibilizar();

        String entrega = pedidoOnline.processarPedido(cliente, dominioPublico, "Emprestimo", null);
        assertEquals("Link digital enviado para rafael@ufjf.br: 'Dom Casmurro'", entrega);
        assertEquals(LivroEstadoAlugado.getInstance(), dominioPublico.getEstado());

        LivroDigital protegido = (LivroDigital) canalOnline.criarLivro(
                13, "Clean Architecture", "Robert Martin", 80.0f, 120.0f, meta
        );
        protegido.setDominioPublico(false);
        protegido.disponibilizar();

        assertThrows(IllegalArgumentException.class, () ->
                pedidoOnline.processarPedido(cliente, protegido, "Emprestimo", null)
        );
    }

    @Test
    void deveAprovarDescontoSimplesPeloAtendenteEDescontoEspecialPeloBibliotecarioNaChain() {
        assertEquals("Atendente de Balcão", atendente.aprovarSolicitacao("Desconto Simples"));
        assertEquals(0.10f, atendente.obterPercentualDesconto("Desconto Simples"), 0.001f);

        assertEquals("Bibliotecário", atendente.aprovarSolicitacao("Desconto Especial"));
        assertEquals(0.20f, atendente.obterPercentualDesconto("Desconto Especial"), 0.001f);

        assertEquals("Diretor da Biblioteca", atendente.aprovarSolicitacao("Isenção Multa Total"));
        assertEquals(1.00f, atendente.obterPercentualDesconto("Isenção Multa Total"), 0.001f);

        CanalOperacaoFactory canalPresencial = new CanalPresencialFactory();

        // 1) Venda presencial com Desconto Simples (10% aprovado pelo Atendente) + Dinheiro
        LivroFisico livro1 = (LivroFisico) canalPresencial.criarLivro(
                20, "Java Como Programar", "Deitel", 100.0f, 200.0f, meta
        );
        livro1.disponibilizar();

        String respSimples = cliente.solicitarAtendimento(
                atendente, canalPresencial, livro1, "Venda", "Desconto Simples", new PagamentoDinheiro()
        );
        assertTrue(respSimples.contains("[Aprovação: Atendente de Balcão]"));
        assertEquals(180.0f, cliente.getTotalGasto(), 0.01f);

        // 2) Venda presencial com Desconto Especial (20% aprovado pelo Bibliotecário) + Cartão (+2%)
        LivroFisico livro2 = (LivroFisico) canalPresencial.criarLivro(
                21, "Engenharia de Software", "Sommerville", 120.0f, 200.0f, meta
        );
        livro2.disponibilizar();

        String respEspecial = cliente.solicitarAtendimento(
                atendente, canalPresencial, livro2, "Venda", "Desconto Especial", new PagamentoCartao()
        );
        assertTrue(respEspecial.contains("[Aprovação: Bibliotecário]"));
        assertEquals(343.20f, cliente.getTotalGasto(), 0.01f);
    }

    @Test
    void deveRecusarSolicitacaoSemAlcadaNaCadeiaDeResponsabilidade() {
        CanalOperacaoFactory canalPresencial = new CanalPresencialFactory();
        LivroFisico livro = (LivroFisico) canalPresencial.criarLivro(
                22, "Redes", "Tanenbaum", 90.0f, 150.0f, meta
        );
        livro.disponibilizar();

        assertThrows(IllegalStateException.class, () ->
                cliente.solicitarAtendimento(
                        atendente, canalPresencial, livro, "Venda", "Desconto 90%", new PagamentoDinheiro()
                )
        );
        assertEquals(LivroEstadoDisponivel.getInstance(), livro.getEstado());
    }

    @Test
    void deveExecutarCicloCompletoComFilaDeEsperaViaMediatorENotificacaoObserver() {
        CanalOperacaoFactory canalPresencial = new CanalPresencialFactory();
        LivroFisico livro = (LivroFisico) canalPresencial.criarLivro(
                30, "Sistemas Operacionais", "Silberschatz", 100.0f, 150.0f, meta
        );
        livro.disponibilizar();

        Cliente outroCliente = new ClienteBuilder()
                .setMatricula(3030)
                .setNome("Camila")
                .setEmail("camila@ufjf.br")
                .build();

        cliente.solicitarAtendimento(atendente, canalPresencial, livro, "Emprestimo", null, null);
        assertEquals(LivroEstadoAlugado.getInstance(), livro.getEstado());

        assertThrows(IllegalStateException.class, () ->
                outroCliente.solicitarAtendimento(atendente, canalPresencial, livro, "Emprestimo", null, null)
        );

        outroCliente.entrarFilaEspera(livro);
        assertNull(outroCliente.getUltimaNotificacao());

        livro.disponibilizar();
        assertEquals("O livro 'Sistemas Operacionais' está disponível!", outroCliente.getUltimaNotificacao());
    }

    @Test
    void deveCancelarReservaEEmprestimoERecusarCancelamentoDeVendaConcluida() {
        CanalOperacaoFactory canalPresencial = new CanalPresencialFactory();
        CanalOperacaoFactory canalOnline = new CanalOnlineFactory();

        // 1) Reserva presencial -> cancelamento retorna estado para Disponível
        ProcessamentoPedido pedidoPresencial = canalPresencial.criarProcessamentoPedido();
        LivroFisico fisico = (LivroFisico) canalPresencial.criarLivro(41, "Livro Reserva", "Autor", 50.0f, 80.0f, meta);
        fisico.disponibilizar();

        pedidoPresencial.processarPedido(cliente, fisico, "Reserva", null);
        assertEquals(LivroEstadoReservado.getInstance(), fisico.getEstado());

        String cancelamentoReserva = pedidoPresencial.cancelarPedido(cliente, fisico, "Reserva");
        assertTrue(cancelamentoReserva.startsWith("Reserva cancelada |"));
        assertEquals(LivroEstadoDisponivel.getInstance(), fisico.getEstado());

        // 2) Empréstimo online -> cancelamento retorna estado para Disponível
        ProcessamentoPedido pedidoOnline = canalOnline.criarProcessamentoPedido();
        LivroDigital ebook = (LivroDigital) canalOnline.criarLivro(42, "O Cortiço", "Aluísio Azevedo", 0.0f, 0.0f, meta);
        ebook.disponibilizar();

        pedidoOnline.processarPedido(cliente, ebook, "Emprestimo", null);
        assertEquals(LivroEstadoAlugado.getInstance(), ebook.getEstado());

        String cancelamentoEmprestimo = pedidoOnline.cancelarPedido(cliente, ebook, "Emprestimo");
        assertTrue(cancelamentoEmprestimo.startsWith("Empréstimo cancelado |"));
        assertEquals(LivroEstadoDisponivel.getInstance(), ebook.getEstado());

        // 3) Venda física já concluída (estado terminal Vendido) não permite cancelamento
        pedidoPresencial.processarPedido(cliente, fisico, "Venda", new PagamentoDinheiro());
        assertEquals(LivroEstadoVendido.getInstance(), fisico.getEstado());
        assertThrows(IllegalStateException.class, () ->
                pedidoPresencial.cancelarPedido(cliente, fisico, "Venda")
        );

        // 4) Operação inexistente e canal incompatível
        assertThrows(IllegalArgumentException.class, () -> ServicoCanalFactory.obterOperacao("Doacao"));
        assertThrows(IllegalArgumentException.class, () ->
                pedidoPresencial.processarPedido(cliente, ebook, "Venda", new PagamentoDinheiro())
        );
    }

    @Test
    void deveCalcularEIsentarMultaDeAtrasoViaDiretorNaCadeia() {
        LivroFisico livro = new LivroFisico(50, "Compiladores", "Aho", 110.0f, 160.0f, meta);
        livro.setDiasAtraso(5); // 5 * 2.0 = R$ 10.00
        assertEquals(10.0, livro.calcularMulta(), 0.01);

        String resp = AtendimentoMediator.getInstance()
                .quitarMultaAtraso(cliente, atendente, livro, "Isenção Multa Total", new PagamentoDinheiro());
        assertEquals("Multa isenta por Diretor da Biblioteca para Rafael", resp);
        assertEquals(0.0, livro.calcularMulta(), 0.01);
    }
}
