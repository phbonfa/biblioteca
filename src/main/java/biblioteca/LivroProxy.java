package biblioteca;

import java.util.List;

public class LivroProxy implements ILivro {

    private Livro livroReal;
    private Integer codigo;

    public LivroProxy(Integer codigo) {
        this.codigo = codigo;
    }

    @Override
    public List<String> obterDadosCatalograficos() {
        if (this.livroReal == null) {
            this.livroReal = BD.getInstance().getLivro(this.codigo);
        }
        return this.livroReal.obterDadosCatalograficos();
    }

    @Override
    public List<Float> obterDadosPatrimoniais(Bibliotecario bibliotecario) {
        if (bibliotecario == null) {
            throw new IllegalArgumentException("Bibliotecário não autorizado");
        }
        if (this.livroReal == null) {
            this.livroReal = BD.getInstance().getLivro(this.codigo);
        }
        return this.livroReal.obterDadosPatrimoniais(bibliotecario);
    }
}
