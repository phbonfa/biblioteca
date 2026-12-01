package biblioteca;

import java.util.ArrayList;
import java.util.List;

public abstract class FuncionarioAprovador {

    protected List<String> listaSolicitacoes = new ArrayList<>();
    private FuncionarioAprovador superior;

    public FuncionarioAprovador getSuperior() {
        return superior;
    }

    public void setSuperior(FuncionarioAprovador superior) {
        this.superior = superior;
    }

    public abstract String getDescricaoCargo();

    public String aprovarSolicitacao(String tipoSolicitacao) {
        if (listaSolicitacoes.contains(tipoSolicitacao)) {
            return getDescricaoCargo();
        } else {
            if (superior != null) {
                return superior.aprovarSolicitacao(tipoSolicitacao);
            } else {
                return "Sem aprovação";
            }
        }
    }
}
