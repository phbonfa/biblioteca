package biblioteca;

public class LivroEstadoDisponivel extends LivroEstado {

    private static LivroEstadoDisponivel instance = new LivroEstadoDisponivel();

    private LivroEstadoDisponivel() {}

    public static LivroEstadoDisponivel getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Disponível";
    }

    @Override
    public boolean reservar(Livro livro) {
        livro.setEstado(LivroEstadoReservado.getInstance());
        return true;
    }

    @Override
    public boolean alugar(Livro livro) {
        livro.setEstado(LivroEstadoAlugado.getInstance());
        return true;
    }

    @Override
    public boolean vender(Livro livro) {
        livro.setEstado(LivroEstadoVendido.getInstance());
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

    @Override
    public boolean descartar(Livro livro) {
        livro.setEstado(LivroEstadoDescartado.getInstance());
        return true;
    }
}
