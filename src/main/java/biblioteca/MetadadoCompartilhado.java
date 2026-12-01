package biblioteca;

public class MetadadoCompartilhado {

    private String genero;
    private String editora;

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
