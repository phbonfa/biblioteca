package biblioteca.acervo;

public class MetadadoCompartilhado {
    private final String genero;
    private final String editora;

    public MetadadoCompartilhado(String genero, String editora) {
        this.genero = genero;
        this.editora = editora;
    }

    public String getGenero() {
        return genero;
    }

    public String getEditora() {
        return editora;
    }
}
