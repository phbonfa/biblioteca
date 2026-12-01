package biblioteca;

import java.util.Observer;
import java.util.Observable;

public class Cliente implements Observer {
    private int matricula;
    private String nome;

    public Cliente(int matricula, String nome) {
        this.matricula = matricula;
        this.nome = nome;
    }

    public int getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public void update(Observable o, Object arg) {}
}
