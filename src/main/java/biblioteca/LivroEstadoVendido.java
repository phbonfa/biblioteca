package biblioteca;

public class LivroEstadoVendido extends LivroEstado {

    private static LivroEstadoVendido instance = new LivroEstadoVendido();

    private LivroEstadoVendido() {}

    public static LivroEstadoVendido getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Vendido";
    }
}
