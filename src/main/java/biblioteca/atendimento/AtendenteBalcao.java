package biblioteca.atendimento;

public class AtendenteBalcao extends FuncionarioAprovador {

    private String nome;
    private String ultimoAtendimento;

    public AtendenteBalcao(String nome, FuncionarioAprovador superior) {
        this.nome = nome;
        this.listaSolicitacoes.add("Desconto Simples");
        this.politicasDesconto.put("Desconto Simples", 0.10f);
        this.listaSolicitacoes.add("Renovação Simples");
        setSuperior(superior);
    }

    public AtendenteBalcao(FuncionarioAprovador superior) {
        this("Atendente", superior);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getUltimoAtendimento() {
        return ultimoAtendimento;
    }

    public void registrarAtendimento(String mensagem) {
        this.ultimoAtendimento = mensagem;
    }

    @Override
    public String getDescricaoCargo() {
        return "Atendente de Balcão";
    }
}
