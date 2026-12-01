package biblioteca.livro;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import biblioteca.acervo.ItemAcervo;
import biblioteca.acervo.MetadadoCompartilhado;
import biblioteca.atendimento.Bibliotecario;
import biblioteca.livro.estado.LivroEstado;
import biblioteca.livro.estado.LivroEstadoCadastrado;
import biblioteca.livro.estado.LivroEstadoDisponivel;
import biblioteca.pagamento.IPrecoMoeda;
import biblioteca.pagamento.MoedaAdapter;
import biblioteca.pagamento.PrecoReal;

public abstract class Livro extends Observable implements ILivro, ItemAcervo, Cloneable {

    private Integer codigo;
    private String titulo;
    private String autor;
    private Float valorAquisicao;
    private Float valorReposicao;
    private PrecoReal precoVenda;

    private MetadadoCompartilhado metadado;
    private LivroEstado estado;
    private List<Observer> observadores;
    private boolean alterado;

    private double diasAtraso;
    private double taxaDiaria;

    public Livro(Integer codigo, String titulo, String autor, Float valorAquisicao,
                 Float valorReposicao, MetadadoCompartilhado metadado) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.valorAquisicao = valorAquisicao;
        this.valorReposicao = valorReposicao;
        this.precoVenda = new PrecoReal(valorReposicao != null ? valorReposicao : 0.0f);
        this.metadado = metadado;
        this.taxaDiaria = 2.0;
        this.estado = LivroEstadoCadastrado.getInstance();
        this.observadores = new ArrayList<>();
        this.alterado = false;
    }

    @Override
    public synchronized void addObserver(Observer o) {
        if (o != null && !this.observadores.contains(o)) {
            this.observadores.add(o);
        }
    }

    @Override
    public synchronized void deleteObserver(Observer o) {
        this.observadores.remove(o);
    }

    @Override
    public synchronized void deleteObservers() {
        this.observadores.clear();
    }

    @Override
    public synchronized int countObservers() {
        return this.observadores.size();
    }

    @Override
    protected synchronized void setChanged() {
        this.alterado = true;
    }

    @Override
    protected synchronized void clearChanged() {
        this.alterado = false;
    }

    @Override
    public synchronized boolean hasChanged() {
        return this.alterado;
    }

    @Override
    public void notifyObservers() {
        notifyObservers(null);
    }

    @Override
    public void notifyObservers(Object arg) {
        List<Observer> snapshot;
        synchronized (this) {
            if (!this.alterado) {
                return;
            }
            snapshot = new ArrayList<>(this.observadores);
            clearChanged();
        }
        for (Observer observer : snapshot) {
            observer.update(this, arg);
        }
    }

    public void definirPrecoEmDolar(IPrecoMoeda precoDolar, float cotacaoDolar) {
        MoedaAdapter adapter = new MoedaAdapter(precoDolar, cotacaoDolar);
        this.precoVenda = adapter;
        this.valorReposicao = adapter.getValorReal();
    }

    public PrecoReal getPrecoVenda() {
        return precoVenda;
    }

    public void setPrecoVenda(PrecoReal precoVenda) {
        this.precoVenda = precoVenda;
        if (precoVenda != null) {
            this.valorReposicao = precoVenda.getValorReal();
        }
    }

    @Override
    public List<String> obterDadosCatalograficos() {
        return Arrays.asList(
            this.titulo,
            this.autor,
            this.metadado != null ? this.metadado.getGenero() : "Geral"
        );
    }

    @Override
    public List<Float> obterDadosPatrimoniais(Bibliotecario bibliotecario) {
        return Arrays.asList(this.valorAquisicao, this.valorReposicao);
    }

    public void setEstado(LivroEstado novoEstado) {
        this.estado = novoEstado;
        if (novoEstado == LivroEstadoDisponivel.getInstance()) {
            setChanged();
            notifyObservers("O livro '" + this.titulo + "' está disponível!");
        }
    }

    public LivroEstado getEstado() {
        return this.estado;
    }

    public boolean cadastrar() {
        return this.estado.cadastrar(this);
    }

    public boolean disponibilizar() {
        return this.estado.disponibilizar(this);
    }

    public boolean reservar() {
        return this.estado.reservar(this);
    }

    public boolean alugar() {
        return this.estado.alugar(this);
    }

    public boolean vender() {
        return this.estado.vender(this);
    }

    public boolean restaurar() {
        return this.estado.restaurar(this);
    }

    public boolean extraviar() {
        return this.estado.extraviar(this);
    }

    public boolean descartar() {
        return this.estado.descartar(this);
    }

    public boolean cancelarOperacao(String tipoOperacao) {
        if ("Reserva".equals(tipoOperacao) || "Emprestimo".equals(tipoOperacao)) {
            return disponibilizar();
        } else if ("Venda".equals(tipoOperacao)) {
            return false;
        }
        throw new IllegalArgumentException("Operação inválida");
    }

    public LivroMemento salvarEstado() {
        return new LivroMemento(
            this.codigo,
            this.titulo,
            this.autor,
            this.valorAquisicao,
            this.valorReposicao,
            this.precoVenda != null ? this.precoVenda.clone() : null,
            this.metadado,
            this.estado
        );
    }

    public void restaurarEstado(LivroMemento memento) {
        this.codigo = memento.getCodigo();
        this.titulo = memento.getTitulo();
        this.autor = memento.getAutor();
        this.valorAquisicao = memento.getValorAquisicao();
        this.valorReposicao = memento.getValorReposicao();
        this.precoVenda = memento.getPrecoVendaSalvo() != null
                ? memento.getPrecoVendaSalvo().clone()
                : new PrecoReal(this.valorReposicao != null ? this.valorReposicao : 0.0f);
        this.metadado = memento.getMetadadoSalvo();
        this.estado = memento.getEstadoSalvo();
    }

    public double calcularMulta() {
        return this.diasAtraso * this.taxaDiaria;
    }

    public abstract boolean aceitaCanalPresencial();

    public abstract boolean aceitaCanalOnline();

    @Override
    public String exibirEstrutura() {
        return "Livro [" + this.codigo + "]: " + this.titulo + " - " + this.autor;
    }

    @Override
    public Livro clone() throws CloneNotSupportedException {
        Livro copia = (Livro) super.clone();
        copia.observadores = new ArrayList<>();
        copia.alterado = false;
        if (this.precoVenda != null) {
            copia.precoVenda = this.precoVenda.clone();
        }
        return copia;
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Float getValorAquisicao() {
        return valorAquisicao;
    }

    public void setValorAquisicao(Float valorAquisicao) {
        this.valorAquisicao = valorAquisicao;
    }

    public Float getValorReposicao() {
        return this.precoVenda != null ? this.precoVenda.getValorReal() : this.valorReposicao;
    }

    public void setValorReposicao(Float valorReposicao) {
        this.valorReposicao = valorReposicao;
        if (this.precoVenda != null) {
            this.precoVenda.setValorReal(valorReposicao != null ? valorReposicao : 0.0f);
        }
    }

    public MetadadoCompartilhado getMetadado() {
        return metadado;
    }

    public void setMetadado(MetadadoCompartilhado metadado) {
        this.metadado = metadado;
    }

    public double getDiasAtraso() {
        return diasAtraso;
    }

    public void setDiasAtraso(double diasAtraso) {
        this.diasAtraso = diasAtraso;
    }

    public double getTaxaDiaria() {
        return taxaDiaria;
    }

    public void setTaxaDiaria(double taxaDiaria) {
        this.taxaDiaria = taxaDiaria;
    }
}
