package biblioteca;

public abstract class LivroEstado {

    public abstract String getEstado();

    public boolean cadastrar(Livro livro) {
        return false;
    }

    public boolean disponibilizar(Livro livro) {
        return false;
    }

    public boolean reservar(Livro livro) {
        return false;
    }

    public boolean alugar(Livro livro) {
        return false;
    }

    public boolean vender(Livro livro) {
        return false;
    }

    public boolean restaurar(Livro livro) {
        return false;
    }

    public boolean extraviar(Livro livro) {
        return false;
    }

    public boolean descartar(Livro livro) {
        return false;
    }
}
