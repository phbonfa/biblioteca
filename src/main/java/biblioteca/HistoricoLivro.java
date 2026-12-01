package biblioteca;

import java.util.Stack;

public class HistoricoLivro {

    private Stack<LivroMemento> historico;

    public HistoricoLivro() {
        this.historico = new Stack<>();
    }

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
