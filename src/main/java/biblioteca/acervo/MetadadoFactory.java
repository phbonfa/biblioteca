package biblioteca.acervo;

import java.util.HashMap;
import java.util.Map;

public class MetadadoFactory {
    private static Map<String, MetadadoCompartilhado> metadados = new HashMap<>();

    public static MetadadoCompartilhado getMetadado(String genero, String editora) {
        String chave = genero + "-" + editora;
        MetadadoCompartilhado metadado = metadados.get(chave);
        if (metadado == null) {
            metadado = new MetadadoCompartilhado(genero, editora);
            metadados.put(chave, metadado);
        }
        return metadado;
    }

    public static int getTotalMetadados() {
        return metadados.size();
    }

    public static void limparPool() {
        metadados.clear();
    }
}
