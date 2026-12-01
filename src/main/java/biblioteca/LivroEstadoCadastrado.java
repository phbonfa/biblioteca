package biblioteca;

public class LivroEstadoCadastrado extends LivroEstado {

    private static LivroEstadoCadastrado instance = new LivroEstadoCadastrado();

    private LivroEstadoCadastrado() {}

    public static LivroEstadoCadastrado getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Cadastrado";
    }

    @Override
    public boolean disponibilizar(Livro livro) {
        livro.setEstado(LivroEstadoDisponivel.getInstance());
        return true;
    }

    @Override
    public boolean reservar(Livro livro) {
        livro.setEstado(LivroEstadoReservado.getInstance());
        return true;
    }

    @Override
    public boolean restaurar(Livro livro) {
        livro.setEstado(LivroEstadoEmRestauracao.getInstance());
        return true;
    }
}
