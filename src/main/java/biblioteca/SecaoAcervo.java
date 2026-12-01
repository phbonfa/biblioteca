package biblioteca;

import java.util.ArrayList;
import java.util.List;

public class SecaoAcervo implements ItemAcervo {

    private String nome;
    private List<ItemAcervo> itens;

    public SecaoAcervo(String nome) {
        this.nome = nome;
        this.itens = new ArrayList<>();
    }

    public void addItem(ItemAcervo item) {
        this.itens.add(item);
    }

    public List<ItemAcervo> getItens() {
        return this.itens;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String exibirEstrutura() {
        StringBuilder saida = new StringBuilder();
        saida.append("Seção: ").append(this.nome).append("\n");
        for (ItemAcervo item : this.itens) {
            saida.append(item.exibirEstrutura()).append("\n");
        }
        return saida.toString();
    }
}
