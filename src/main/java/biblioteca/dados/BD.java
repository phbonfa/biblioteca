package biblioteca.dados;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import biblioteca.atendimento.Bibliotecario;
import biblioteca.cliente.Cliente;
import biblioteca.livro.Livro;

public class BD {

    private static BD instance = new BD();

    private Map<Integer, Livro> livros;
    private Map<Integer, Cliente> clientes;
    private Map<Integer, Bibliotecario> bibliotecarios;
    private List<String> historicoTransacoes;

    private BD() {
        this.livros = new HashMap<>();
        this.clientes = new HashMap<>();
        this.bibliotecarios = new HashMap<>();
        this.historicoTransacoes = new ArrayList<>();
    }

    public static BD getInstance() {
        return instance;
    }

    public void addLivro(Livro livro) {
        this.livros.put(livro.getCodigo(), livro);
    }

    public Livro getLivro(Integer codigo) {
        return this.livros.get(codigo);
    }

    public List<Livro> getTodosLivros() {
        return new ArrayList<>(this.livros.values());
    }

    public void addCliente(Cliente cliente) {
        this.clientes.put(cliente.getMatricula(), cliente);
    }

    public Cliente getCliente(Integer matricula) {
        return this.clientes.get(matricula);
    }

    public void addBibliotecario(Bibliotecario bibliotecario) {
        this.bibliotecarios.put(bibliotecario.getRegistro(), bibliotecario);
    }

    public Bibliotecario getBibliotecario(Integer registro) {
        return this.bibliotecarios.get(registro);
    }

    public void registrarTransacao(String descricao) {
        this.historicoTransacoes.add(descricao);
    }

    public List<String> getHistoricoTransacoes() {
        return this.historicoTransacoes;
    }

    public void limparBanco() {
        this.livros.clear();
        this.clientes.clear();
        this.bibliotecarios.clear();
        this.historicoTransacoes.clear();
    }
}
