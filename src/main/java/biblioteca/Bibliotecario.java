package biblioteca;

public class Bibliotecario {
    private int registro;
    private String nome;

    public Bibliotecario(int registro, String nome) {
        this.registro = registro;
        this.nome = nome;
    }

    public int getRegistro() {
        return registro;
    }

    public String getNome() {
        return nome;
    }
}
