package biblioteca;

public class LivroEstadoAlugado extends LivroEstado {

    private static LivroEstadoAlugado instance = new LivroEstadoAlugado();

    private LivroEstadoAlugado() {}

    public static LivroEstadoAlugado getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Alugado";
    }

    @Override
    public boolean disponibilizar(Livro livro) {
        livro.setEstado(LivroEstadoDisponivel.getInstance());
        return true;
    }

    @Override
    public boolean restaurar(Livro livro) {
        livro.setEstado(LivroEstadoEmRestauracao.getInstance());
        return true;
    }

    @Override
    public boolean extraviar(Livro livro) {
        livro.setEstado(LivroEstadoExtraviado.getInstance());
        return true;
    }
}
