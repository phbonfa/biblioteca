package biblioteca;

public class LivroEstadoReservado extends LivroEstado {

    private static LivroEstadoReservado instance = new LivroEstadoReservado();

    private LivroEstadoReservado() {}

    public static LivroEstadoReservado getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Reservado";
    }

    @Override
    public boolean disponibilizar(Livro livro) {
        livro.setEstado(LivroEstadoDisponivel.getInstance());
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
}
