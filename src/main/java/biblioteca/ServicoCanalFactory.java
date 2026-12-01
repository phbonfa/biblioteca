package biblioteca;

public class ServicoCanalFactory {

    public static IOperacaoCanal obterOperacao(String operacao) {
        Class<?> classe = null;
        Object objeto = null;
        try {
            classe = Class.forName("biblioteca.Operacao" + operacao);
            objeto = classe.getDeclaredConstructor().newInstance();
        } catch (Exception ex) {
            throw new IllegalArgumentException("Operação inexistente");
        }
        if (!(objeto instanceof IOperacaoCanal)) {
            throw new IllegalArgumentException("Operação inválida");
        }
        return (IOperacaoCanal) objeto;
    }
}
