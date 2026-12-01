package biblioteca;

public class LivroEstadoExtraviado extends LivroEstado {

    private static LivroEstadoExtraviado instance = new LivroEstadoExtraviado();

    private LivroEstadoExtraviado() {}

    public static LivroEstadoExtraviado getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Extraviado";
    }

    @Override
    public boolean disponibilizar(Livro livro) {
        livro.setEstado(LivroEstadoDisponivel.getInstance());
        return true;
    }
}
