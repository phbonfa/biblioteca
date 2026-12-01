package biblioteca;

import java.util.List;

public interface ICliente {
    List<String> obterDadosPublicos();
    List<Float> obterHistoricoFinanceiro(Bibliotecario bibliotecario);
}
