package biblioteca.atendimento;

public class Bibliotecario extends FuncionarioAprovador {

    private int registro;
    private String nome;

    public Bibliotecario(int registro, String nome) {
        this.registro = registro;
        this.nome = nome;
        this.listaSolicitacoes.add("Desconto Especial");
        this.politicasDesconto.put("Desconto Especial", 0.20f);
        this.listaSolicitacoes.add("Empréstimo Obra Rara");
    }

    public Bibliotecario(int registro, String nome, FuncionarioAprovador superior) {
        this(registro, nome);
        setSuperior(superior);
    }

    public Bibliotecario(FuncionarioAprovador superior) {
        this(0, "Bibliotecário", superior);
    }

    public int getRegistro() {
        return registro;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String getDescricaoCargo() {
        return "Bibliotecário";
    }
}
