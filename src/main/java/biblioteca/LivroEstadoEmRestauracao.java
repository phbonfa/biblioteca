package biblioteca;

public class LivroEstadoEmRestauracao extends LivroEstado {

    private static LivroEstadoEmRestauracao instance = new LivroEstadoEmRestauracao();

    private LivroEstadoEmRestauracao() {}

    public static LivroEstadoEmRestauracao getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Em Restauração";
    }

    @Override
    public boolean disponibilizar(Livro livro) {
        livro.setEstado(LivroEstadoDisponivel.getInstance());
        return true;
    }

    @Override
    public boolean descartar(Livro livro) {
        livro.setEstado(LivroEstadoDescartado.getInstance());
        return true;
    }
}
