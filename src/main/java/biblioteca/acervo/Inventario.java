package biblioteca.acervo;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import biblioteca.livro.Livro;
import biblioteca.livro.LivroDigital;
import biblioteca.livro.estado.LivroEstadoDisponivel;

public class Inventario implements Iterable<Livro> {

    private ItemAcervo raiz;

    public Inventario(ItemAcervo raiz) {
        this.raiz = raiz;
    }

    public Inventario(List<Livro> livros) {
        SecaoAcervo secao = new SecaoAcervo("Acervo Geral");
        for (Livro livro : livros) {
            secao.addItem(livro);
        }
        this.raiz = secao;
    }

    @Override
    public Iterator<Livro> iterator() {
        return new AcervoDepthFirstIterator(this.raiz);
    }

    public int contarTotalLivros() {
        int quantidade = 0;
        for (Livro ignored : this) {
            quantidade++;
        }
        return quantidade;
    }

    public int contarLivrosDisponiveis() {
        int quantidade = 0;
        for (Livro livro : this) {
            if (livro.getEstado() == LivroEstadoDisponivel.getInstance()) {
                quantidade++;
            }
        }
        return quantidade;
    }

    public List<LivroDigital> listarLivrosDigitaisDisponiveis() {
        List<LivroDigital> disponiveis = new ArrayList<>();
        for (Livro livro : this) {
            if (livro instanceof LivroDigital && livro.getEstado() == LivroEstadoDisponivel.getInstance()) {
                disponiveis.add((LivroDigital) livro);
            }
        }
        return disponiveis;
    }

    private static class AcervoDepthFirstIterator implements Iterator<Livro> {

        private Deque<Iterator<ItemAcervo>> pilha = new ArrayDeque<>();
        private Livro proximoLivro;

        public AcervoDepthFirstIterator(ItemAcervo raiz) {
            if (raiz != null) {
                this.pilha.push(Collections.singletonList(raiz).iterator());
                avancarParaProximo();
            }
        }

        private void avancarParaProximo() {
            this.proximoLivro = null;
            while (!this.pilha.isEmpty()) {
                Iterator<ItemAcervo> atual = this.pilha.peek();
                if (!atual.hasNext()) {
                    this.pilha.pop();
                } else {
                    ItemAcervo item = atual.next();
                    if (item instanceof Livro) {
                        this.proximoLivro = (Livro) item;
                        return;
                    } else if (item instanceof SecaoAcervo) {
                        this.pilha.push(((SecaoAcervo) item).getItens().iterator());
                    }
                }
            }
        }

        @Override
        public boolean hasNext() {
            return this.proximoLivro != null;
        }

        @Override
        public Livro next() {
            if (this.proximoLivro == null) {
                throw new NoSuchElementException("Não há mais livros no inventário");
            }
            Livro retorno = this.proximoLivro;
            avancarParaProximo();
            return retorno;
        }
    }
}
