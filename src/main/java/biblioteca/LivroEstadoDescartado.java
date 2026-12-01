package biblioteca;

public class LivroEstadoDescartado extends LivroEstado {

    private static LivroEstadoDescartado instance = new LivroEstadoDescartado();

    private LivroEstadoDescartado() {}

    public static LivroEstadoDescartado getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Descartado";
    }
}
