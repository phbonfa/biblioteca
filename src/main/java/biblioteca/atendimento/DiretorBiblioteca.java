package biblioteca.atendimento;

public class DiretorBiblioteca extends FuncionarioAprovador {

    private String nome;

    public DiretorBiblioteca(String nome, FuncionarioAprovador superior) {
        this.nome = nome;
        this.listaSolicitacoes.add("Descarte Acervo");
        this.listaSolicitacoes.add("Isenção Multa Total");
        this.politicasDesconto.put("Isenção Multa Total", 1.00f);
        setSuperior(superior);
    }

    public DiretorBiblioteca(FuncionarioAprovador superior) {
        this("Diretor", superior);
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String getDescricaoCargo() {
        return "Diretor da Biblioteca";
    }
}
