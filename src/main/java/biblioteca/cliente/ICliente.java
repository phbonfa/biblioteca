package biblioteca.cliente;

import java.util.List;
import biblioteca.atendimento.Bibliotecario;

public interface ICliente {
    List<String> obterDadosPublicos();
    List<Float> obterHistoricoFinanceiro(Bibliotecario bibliotecario);
}
