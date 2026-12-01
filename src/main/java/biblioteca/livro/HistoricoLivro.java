package biblioteca.livro;

import java.util.ArrayDeque;
import java.util.Deque;

public class HistoricoLivro {
    private Deque<LivroMemento> historico = new ArrayDeque<>();

    public void salvar(LivroMemento memento) {
        this.historico.push(memento);
    }

    public LivroMemento desfazer() {
        if (this.historico.isEmpty()) {
            throw new IllegalStateException("Nenhum estado anterior disponível");
        }
        return this.historico.pop();
    }

    public boolean isEmpty() {
        return this.historico.isEmpty();
    }
}
