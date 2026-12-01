package biblioteca;

import java.util.List;

public interface ILivro {
    List<String> obterDadosCatalograficos();
    List<Float> obterDadosPatrimoniais(Bibliotecario bibliotecario);
}
