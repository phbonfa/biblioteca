package biblioteca;

import java.util.Arrays;
import java.util.List;
import java.util.Observable;
import java.util.Observer;

public class Cliente implements ICliente, Observer {

    private int matricula;
    private String nome;
    private String email;
    private Float saldoDevedor;
    private Float totalGasto;
    private String ultimaNotificacao;

    public Cliente() {
        this.saldoDevedor = 0.0f;
        this.totalGasto = 0.0f;
    }

    public Cliente(int matricula, String nome, String email, Float saldoDevedor, Float totalGasto) {
        this.matricula = matricula;
        this.nome = nome;
        this.email = email;
        this.saldoDevedor = saldoDevedor;
        this.totalGasto = totalGasto;
    }

    public Cliente(int matricula) {
        this.matricula = matricula;
        Cliente objeto = BD.getInstance().getCliente(matricula);
        this.nome = objeto.nome;
        this.email = objeto.email;
        this.saldoDevedor = objeto.saldoDevedor;
        this.totalGasto = objeto.totalGasto;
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
        this.ultimaNotificacao = String.valueOf(arg);
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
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
}
