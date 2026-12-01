package biblioteca.acervo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SecaoAcervo implements ItemAcervo {

    private String nome;
    private List<ItemAcervo> itens = new ArrayList<>();

    public SecaoAcervo(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void addItem(ItemAcervo item) {
        this.itens.add(item);
    }

    public List<ItemAcervo> getItens() {
        return Collections.unmodifiableList(this.itens);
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

    @Override
    public String aceitar(AcervoVisitor visitor) {
        return visitor.visitarSecao(this);
    }
}
