package biblioteca.livro;

import java.util.List;
import biblioteca.atendimento.Bibliotecario;

public interface ILivro {
    List<String> obterDadosCatalograficos();
    List<Float> obterDadosPatrimoniais(Bibliotecario bibliotecario);
}
