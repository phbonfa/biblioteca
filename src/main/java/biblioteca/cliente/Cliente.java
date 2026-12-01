package biblioteca.cliente;

import java.util.Arrays;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import biblioteca.atendimento.AtendenteBalcao;
import biblioteca.atendimento.AtendimentoMediator;
import biblioteca.atendimento.Bibliotecario;
import biblioteca.livro.Livro;
import biblioteca.pagamento.PagamentoStrategy;
import biblioteca.pedido.CanalOperacaoFactory;

public class Cliente implements ICliente, Observer {

    private int matricula;
    private String nome;
    private String email;
    private Float saldoDevedor;
    private Float totalGasto;
    private String ultimaNotificacao;
    private AtendimentoMediator mediator;

    Cliente() {
        this.saldoDevedor = 0.0f;
        this.totalGasto = 0.0f;
        this.mediator = AtendimentoMediator.getInstance();
    }

    @Override
    public List<String> obterDadosPublicos() {
        return Arrays.asList(String.valueOf(this.matricula), this.nome, this.email);
    }

    @Override
    public List<Float> obterHistoricoFinanceiro(Bibliotecario bibliotecario) {
        return Arrays.asList(this.saldoDevedor, this.totalGasto);
    }

    @Override
    public void update(Observable livro, Object arg) {
        if (arg != null) {
            this.ultimaNotificacao = arg.toString();
        }
    }

    public void entrarFilaEspera(Livro livro) {
        this.mediator.registrarInteresseLivro(this, livro);
    }

    public String solicitarAtendimento(AtendenteBalcao atendente, CanalOperacaoFactory canalFactory,
                                       Livro livro, String tipoOperacao,
                                       String solicitacaoEspecial, PagamentoStrategy pagamento) {
        return this.mediator.processarSolicitacaoCliente(
                this, atendente, canalFactory, livro, tipoOperacao, solicitacaoEspecial, pagamento
        );
    }

    public int getMatricula() {
        return matricula;
    }

    void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Float getSaldoDevedor() {
        return saldoDevedor;
    }

    public void setSaldoDevedor(Float saldoDevedor) {
        this.saldoDevedor = saldoDevedor;
    }

    public Float getTotalGasto() {
        return totalGasto;
    }

    public void setTotalGasto(Float totalGasto) {
        this.totalGasto = totalGasto;
    }

    public String getUltimaNotificacao() {
        return ultimaNotificacao;
    }

    public AtendimentoMediator getMediator() {
        return mediator;
    }

    public void setMediator(AtendimentoMediator mediator) {
        this.mediator = mediator;
    }
}
