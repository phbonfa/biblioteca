package biblioteca;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Inventario implements Iterable<Livro> {

    private List<Livro> livros;

    public Inventario(List<Livro> livros) {
        this.livros = livros;
    }

    public Inventario() {
        this.livros = BD.getInstance().getTodosLivros();
    }

    @Override
    public Iterator<Livro> iterator() {
        return this.livros.iterator();
    }

    public int contarTotalLivros() {
        int quantidade = 0;
        Iterator<Livro> it = this.livros.iterator();
        while (it.hasNext()) {
            it.next();
            quantidade++;
        }
        return quantidade;
    }

    public int contarLivrosDisponiveis() {
        int quantidade = 0;
        Iterator<Livro> it = this.livros.iterator();
        while (it.hasNext()) {
            Livro livro = it.next();
            if (livro.getEstado() == LivroEstadoDisponivel.getInstance()) {
                quantidade++;
            }
        }
        return quantidade;
    }

    public List<LivroDigital> listarLivrosDigitaisDisponiveis() {
        List<LivroDigital> disponiveis = new ArrayList<>();
        Iterator<Livro> it = this.livros.iterator();
        while (it.hasNext()) {
            Livro livro = it.next();
            if (livro instanceof LivroDigital && livro.getEstado() == LivroEstadoDisponivel.getInstance()) {
                disponiveis.add((LivroDigital) livro);
            }
        }
        return disponiveis;
    }
}
