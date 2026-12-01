package biblioteca.livro;

import java.util.List;
import biblioteca.atendimento.Bibliotecario;
import biblioteca.dados.BD;

public class LivroProxy implements ILivro {

    private Livro livroReal;
    private Integer codigo;

    public LivroProxy(Integer codigo) {
        this.codigo = codigo;
    }

    private Livro carregarLivro() {
        if (this.livroReal == null) {
            Livro encontrado = BD.getInstance().getLivro(this.codigo);
            if (encontrado == null) {
                throw new IllegalArgumentException("Livro não encontrado");
            }
            this.livroReal = encontrado;
        }
        return this.livroReal;
    }

    public boolean isCarregado() {
        return this.livroReal != null;
    }

    @Override
    public List<String> obterDadosCatalograficos() {
        return carregarLivro().obterDadosCatalograficos();
    }

    @Override
    public List<Float> obterDadosPatrimoniais(Bibliotecario bibliotecario) {
        if (bibliotecario == null || bibliotecario.getRegistro() <= 0) {
            throw new IllegalArgumentException("Bibliotecário não autorizado");
        }
        return carregarLivro().obterDadosPatrimoniais(bibliotecario);
    }
}
